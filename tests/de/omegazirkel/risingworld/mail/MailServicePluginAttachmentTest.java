package de.omegazirkel.risingworld.mail;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.List;

import org.junit.Test;

import de.omegazirkel.risingworld.tools.settings.AdminSettingsType;
import net.risingworld.api.Plugin;

public class MailServicePluginAttachmentTest {
    @Test
    public void trustedAttachmentMailIsDurableAndIdempotent() throws Exception {
        Path pluginDirectory = Files.createTempDirectory("oz-mail-plugin-test");
        Files.writeString(pluginDirectory.resolve("settings.default.json"),
                "{\"general\":{\"trustedPluginSenders\":[\"OZ - Marketplace\"],\"mailboxLimit\":20,\"maxPlayerAttachments\":5}}");

        try (Connection connection = DriverManager.getConnection("jdbc:sqlite::memory:")) {
            MailDatabase database = new MailDatabase(connection);
            MailSettings settings = MailSettings.load(new TestPlugin(pluginDirectory));
            MailService service = new MailService(database, settings, null,
                    new MailboxCapacityService(connection));
            MailAttachment attachment = new MailAttachment(
                    "wood", 0, 2, "wood:0:2:100:0::0", 100, (short) 0, "", 0);

            var toggle = settings.adminSettingsEntries().stream()
                    .filter(entry -> "acceptAllPluginSenders".equals(entry.getKey())).findFirst().orElseThrow();
            assertEquals(AdminSettingsType.BOOLEAN, toggle.getType());
            assertTrue(settings.acceptAllPluginSenders);
            assertTrue(service.sendPluginMail("Other", 42, "Buyer", "Title", "Body", List.of(), "open").success());
            assertEquals(MailResultCode.INVALID_REQUEST, service.sendPluginMail(
                    "Other", 42, "Buyer", "Title", "Body", java.util.Collections.nCopies(1025, attachment), "limit").code());
            assertTrue(toggle.write("false"));
            assertEquals(MailResultCode.PLUGIN_NOT_TRUSTED, service.sendPluginMail(
                    "Other", 42, "Buyer", "Title", "Body", List.of(), "closed").code());
            assertTrue(service.canReceivePluginMail(42));
            MailService.MailSendResult first = service.sendPluginMail(
                    "OZ - Marketplace", 42, "Buyer", "Wanted listing", "Delivery",
                    List.of(attachment), "wanted-1-2");
            assertTrue(toggle.write("true"));
            assertEquals(java.util.Set.of("oz - marketplace"), settings.trustedPluginSenders);
            MailService.MailSendResult duplicate = service.sendPluginMail(
                    "OZ - Marketplace", 42, "Buyer", "Wanted listing", "Delivery",
                    List.of(attachment), "wanted-1-2");

            assertTrue(first.success());
            assertTrue(duplicate.success());
            assertEquals(first.mailId(), duplicate.mailId());
            MailDatabase.MailDetail delivered = database.findInboxMail(42, first.mailId()).orElseThrow();
            assertEquals(1, delivered.attachments().size());
            assertEquals(2, delivered.attachments().get(0).amount());
        }
    }

    @Test
    public void trustedPluginSendersUseMultilineAdminField() throws Exception {
        Path pluginDirectory = Files.createTempDirectory("oz-mail-settings-test");
        Files.writeString(pluginDirectory.resolve("settings.default.json"),
                "{\"general\":{\"trustedPluginSenders\":[\"OZ - Land Claim\",\"OZ - Marketplace\"]}}");

        MailSettings settings = MailSettings.load(new TestPlugin(pluginDirectory));
        assertEquals(AdminSettingsType.TEXT, settings.adminSettingsEntries().stream()
                .filter(entry -> "trustedPluginSenders".equals(entry.getKey()))
                .findFirst().orElseThrow().getType());
    }

    private static final class TestPlugin extends Plugin {
        private final String path;

        private TestPlugin(Path path) {
            this.path = path.toString();
        }

        @Override
        public String getPath() {
            return path;
        }

        @Override
        public void onEnable() {
        }

        @Override
        public void onDisable() {
        }
    }
}
