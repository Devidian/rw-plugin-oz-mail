# OZMail

Requires Rising World 0.9.4.5 and OZ Tools 0.37.0. Attachment buttons keep their position and styling as they are enabled or disabled.

**Build baseline:** JDK 25 (`--release 25`) and the bundled Rising World PluginAPI 0.9.4.5 JAR.

Players can hide the Mail shortcut in the plugin settings. It remains visible by default.

OZMail is an in-game Rising World mail plugin for messages, recoverable item
attachments, optional cash on delivery, and plugin-originated mail.

The mail detail view shows attachments in a right-hand panel. Players select an item and use **Take** to claim it individually. COD is charged once before the first claim; paid COD mail remains with the recipient until its remaining attachments are claimed.

It requires OZ Tools. Wallet and Discord Connect integrations are optional.
Item custody and COD are introduced only with durable recovery support.
The administrator audit view localizes known event types and includes the event code when a future type has no translation.

## Plugin mail bridge

The shared OZ Tools `MailBridge` provides API version 3 for text and trusted
plugin-originated attachments. Consumers must use a stable correlation ID;
repeated requests with the same ID return the original completed result.
By default, Mail accepts all plugin senders, including on upgrade. Set
`general.acceptAllPluginSenders` to false in `settings.<world>.json` to enforce
`general.trustedPluginSenders`. Switching modes preserves the list. Attachment callers transfer already-owned custody to
Mail and may probe mailbox capacity before changing external inventory. COD is
not accepted through this bridge. The request sender name must match the
consumer plugin's own `plugin.yml` name.

Consumers that construct a subject dynamically must call
`MailBridge.maxSubjectLength()` and stay within that active server limit. The
default limit is 50 characters; administrators can change it per world.

Plugin-originated attachment mails cannot be returned to a player sender. Their
mail detail instead exposes a one-at-a-time claim action, so a large automated
delivery can be withdrawn in individual attachment stacks without releasing the
remaining custody.

## Operational limits

- `enableCod=false` must remain set until OZ Wallet exposes an atomic,
  idempotent debit/credit operation with correlation lookup.
- Failed or partial inventory mutations are quarantined and shown to
  administrators; they are never retried automatically.
- Clothing attachments retain their concrete `ClothingItem` definition name
  (for example `mininghelmet`) for labels, custody checks, and restoration.
  The inventory attachment picker resolves the localized name from that concrete
  clothing definition before the item is attached.
- Construction attachments retain their concrete `ConstructionItem` definition
  name, texture variant, and custom color for labels, custody checks, and
  restoration.
- The current expiry pass processes at most ten due attachment mails when the
  sender logs in. Operators should use the reconciliation queue for any
  quarantined operation.

See [operations.md](docs/operations.md) for deployment, backup, rollback and
reconciliation procedures.

Existing attachments that already persisted only `constructionitem` or
`clothingitem` cannot be migrated automatically because the concrete definition
ID was not stored. Review those mails through the reconciliation workflow. Do
not downgrade while mails with concrete construction or clothing attachment
names are pending. Mail schema v3 adds a default-zero `item_color` column;
older plugin versions ignore it and would restore pending colored construction
attachments without their color.

## Commands

- `/ozmail` — open the mailbox (initially reports implementation status)
- `/ozmail info` — show plugin information

## Development

```sh
mvn -B -DskipTests package
```

## JSON-only distribution

Settings defaults (`settings.default.json`) and translations (`i18n/*.json`)
are shipped only as JSON. Legacy default and translation `.properties` files
are no longer included. Runtime settings remain world-scoped as
`settings.<world>.json`; migration of an existing `settings.properties` and
its backup remains supported. Updating the package does not delete old files
already present on the server. Use `mvn clean package` for a fresh local
package; ZIP assembly also excludes stale legacy settings and translations.

Object-kit inventory selections use the localized object name. Selected and received attachment summaries follow the viewing player’s language.

## OZ Events integration

Each event code has an `eventLogs.<code>.enabled` world setting and an administrator setting. Missing values default to enabled. The switches only control event reporting.

Event reports use the optional OZ Events provider. Install OZ Tools 0.37.0 or later before installing this plugin.
Gameplay continues when OZ Events is absent. Existing Discord event channel and thread
settings no longer route these reports. Configure the event language, retention and
optional Discord forwarding in OZ Events. Forwarding is disabled by default and
legacy settings do not enable it. Discord Connect 0.25.2 or later provides the optional threaded transport.
