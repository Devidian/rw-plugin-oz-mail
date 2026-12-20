# History

## Unreleased

## [0.6.0] - 2026-12-20

- Mail now accepts all plugin senders by default, including on upgrade. To restrict delivery to your trusted list, turn off “Accept all plugin senders” under Plugin Bridge. Your list is preserved. New default lists include OZ Server Gallery. Message and attachment validation still applies.

## [0.5.3] - 2026-12-18

- Attachment buttons keep their position and styling as they are enabled or disabled.
- Requires Rising World 0.9.4.5 and OZ Tools 0.37.0.

## [0.5.2] - 2026-12-04 | Localized tooltips

- A localized tooltip identifies the compose recipient picker.
- Requires OZ Tools 0.31.3 or later.

## [0.5.1] - 2026-12-01 | Rising World 0.9.4 compatibility

- Update compatibility for Rising World 0.9.4.
- Show technical water drops and smoke in attachment labels using the selected game language.


## [0.5.0] - 2026-11-28 | OZ Events integration

- Administrative mail reconciliation events are available through OZ Events with per-event controls. Previous Discord audit channel settings are ignored.
- Requires OZ Tools 0.31.0 or later. OZ Events is optional.

## [0.4.4] - 2026-11-27 | Attachment custody reads

- Mail now uses one attachment reader for held items when listing and processing messages. It preserves attachment order, custody checks and the existing database transaction.

## [0.4.2] - 2026-10-15 | Discord event threads

- feat: Route Discord mail audit events into a configurable thread.

## [0.4.1] - 2026-10-14 | Clothing labels

- fix: show the localized concrete clothing definition in the attachment inventory list without changing attachment identity or delivery.

## [0.4.0] - 2026-10-13 | Individual attachment claims

- feat: show selectable attachment images and amounts beside mail content and claim one selected item at a time.
- fix: charge COD once before the first attachment claim and retain paid mail instead of returning it during expiry handling.

## [0.3.1] - 2026-10-08 | Mail audit labels

- fix: label single-attachment claims, rejected claim payments, and return-mail audit events in DE/EN; show the raw event code for future unknown audit types.
- build: compile with Java 25 and refresh the bundled Rising World PluginAPI 0.9.3.2 JAR.

## [0.3.0] - 2026-09-30 | Player shortcut visibility

- change: add a per-player Mail shortcut visibility setting.

## [0.2.1] - 2026-09-24 | Mail subject-limit bridge

- feat: expose the active plugin-mail subject limit through the public Mail bridge facade.
- change: raise the default subject limit from 25 to 50 characters.

## [0.2.0] - 2026-09-23 | JSON-only settings runtime

- change: use world-scoped JSON settings only; transfer legacy Properties values manually.

## [0.1.20] - 2026-09-15 | Plugin attachment claims

- feat: let recipients claim trusted plugin-delivered attachments one stack at a time.
- fix: hide the return action for plugin-delivered attachment mail, which cannot be returned to a player sender.
- fix: restore construction attachment amounts and colors with the PluginAPI argument order.

## [0.1.19] - 2026-09-14 | Service NPC mail delivery

- fix: trust `OZ - Service NPC` by default so completed service orders can be delivered through OZ Mail.

## [0.1.18] - 2026-09-13 | Trusted plugin sender defaults

- fix: use the bundled trusted plugin sender list when the configured list is empty.

## [0.1.17] - 2026-09-06 | Item editor and localization fixes

- Show localized object-kit names when selecting attachments.
- Translate selected and received attachment summaries into the viewing player’s language.
- build: ship JSON settings and translations only; retain existing-server migration and backups.

## [0.1.16] - 2026-09-05 | PluginAPI compatibility

- build: update the bundled PluginAPI and JSON settings baseline for the native web release wave.
- change: migrate Mail settings and translations to JSON while retaining existing mailbox data and configuration.

## [0.1.15] - 2026-08-10 | System reports

- feat: deliver trusted system reports without consuming mailbox capacity or triggering a mailbox-full warning.
- fix: show the normal online-delivery notification for trusted quota-exempt system reports.

## [0.1.14] - 2026-08-05 | Trusted plugin senders

- change: trust all canonical OZ plugin senders in the default configuration
- fix: show the trusted-plugin sender list in a tall multiline settings field

## [0.1.13] - 2026-07-31 | Clearer mail feedback

- feat: let players enable or disable the mail-send success confirmation
- fix: show localized success and error message boxes after sending mail
- fix: warn players at login when their mailbox is full

## [0.1.12] - 2026-07-27 | Trusted Marketplace attachments

- feat: add trusted, idempotent plugin attachment delivery for Marketplace wanted listings
- feat: expose a mailbox-capacity probe before external inventory custody changes
- change: trust the canonical `OZ - Marketplace` sender by default

## [0.1.11] - 2026-07-26 | Concrete item attachments

- fix: persist, label, match, and restore concrete clothing definitions instead of `clothingitem`
- fix: persist, label, match, and restore concrete construction definitions instead of `constructionitem`
- fix: preserve custom construction colors across attachment send, claim, return, expiry, and recovery
- db: add a backward-compatible construction color column to Mail schema v3

## [0.1.10] - 2026-07-26 | Highlighted administrator recipients

- feat: highlight administrators in the recipient table with a labeled gold row
- fix: resolve administrator status for online and offline recipients through their persistent player identity

## [0.1.9] - 2026-07-24 | Shared runtime bridges

- refactor: use the synchronized optional Discord bridge
- refactor: keep the plugin entry point limited to lifecycle wiring and event delegation
- change: update the shared OZ Tools dependency to version 0.23.8

## [0.1.8] - 2026-07-21 | Shared Tools update

- change: update the shared OZ Tools dependency to version 0.23.1

## [0.1.7] - 2026-07-20 | Advanced button controls

- change: use the stable shared OZ button controls in mailbox and settings overlays

## [0.1.6] - 2026-07-20 | Settings localization

- fix: localize the recipient-list time-window setting in the admin settings UI

## [0.1.5] - 2026-07-20 | Update metadata

- change: publish the canonical GitHub release source for OZ Tools update management

## [0.1.4] - 2026-07-17 | Mail workflow refinements

- fix: show a claim-specific success message and require confirmation before a COD attachment claim
- fix: align compose recipient picker and static field limits with the Mail overlay layout
- change: rename the player tab to recipients
- feat: select the COD currency from the Wallet currency dropdown
- feat: let players configure their own recipient-list period, defaulting to the server value

## [0.1.3] - 2026-07-17 | Release package validation

- fix: validate the distributable ZIP in CI using the Maven package lifecycle

## [0.1.2] - 2026-07-17 | Shared runtime dependency repair

- fix: require OZTools 0.22.2 for exact persisted-player lookup

## [0.1.1] - 2026-07-17 | Release packaging repair

- fix: install the bundled PluginAPI in CI before resolving dependencies

## [0.1.0] - 2026-07-16 | Initial secure mail release

- Added durable mail journal, recovery quarantine, mailbox UI, attachment custody send/claim/return/expiry flows, settings, operational administration and localized UI.
- Added text-only MailBridge v1 with trusted sender configuration and caller-correlation idempotency.
- Added SQLite persistence regression tests.
- Added bilingual operator runbook for deployment, backup, rollback and reconciliation.
- Added an administrator-only, auditable resolution for quarantined send operations. It requires an explicit verification reason and only records an externally confirmed custody outcome; it never moves inventory or Wallet funds.
- Added direct lookup of quarantined operations by mail or correlation ID for administrator review.
- Added read-only reconciliation queue filters by operation type.
- Added optional, default-disabled Discord audit forwarding for verified send resolutions without mail contents or player names.
- Added attachment item and amount details to inbox and outbox mail views.
- Hardened MailBridge sender identity: caller-supplied aliases are rejected.
- Added optional COD compose fields and Wallet-backed, idempotent COD claim settlement.
- Added audited administrator reconciliation for quarantined post-payment COD claims, including idempotent refunds.
