
# AegisAuth

A fork of [LibreLogin](https://github.com/kyngs/LibreLogin) (formerly LibrePremium) — an open-source, multiplatform, and highly customizable authentication plugin with outstanding features and API.

# Quick information

[![Build](https://github.com/ShadowGamerIND37/AegisAuth/actions/workflows/build.yml/badge.svg)](https://github.com/ShadowGamerIND37/AegisAuth/actions/workflows/build.yml)

<img src="https://img.shields.io/badge/Java%20version-%2021+-blue?style=for-the-badge&logo=java&logoColor=white"
alt="Plugin requires Java 21 or newer"></img>

<a href="https://discord.gg/HP3CSfCv2v">
<img src="https://img.shields.io/badge/Discord-%20SUPPORT-blue?style=for-the-badge&logo=discord&logoColor=white" 
alt="Support available on Discord"></img>
</a>
<a href="https://github.com/kyngs/LibreLogin/wiki">
<img src="https://img.shields.io/badge/Documentation-555555?style=for-the-badge&logo=wikipedia" alt="Documentation on the Wiki"></img>
</a>

<a href="https://github.com/ShadowGamerIND37/AegisAuth/graphs/contributors">
<img src="https://img.shields.io/badge/Contributors-Credits-blue?style=for-the-badge" 
alt="Contributors listed"></img>
</a>

# Download

Grab the latest build directly from the [releases page](https://github.com/ShadowGamerIND37/AegisAuth/releases):

**[⬇ Direct download: AegisAuth.jar](https://github.com/ShadowGamerIND37/AegisAuth/releases/latest/download/AegisAuth.jar)**

Every push is compiled by GitHub Actions, so the jar attached to the latest release is always up to date. To build the plugin yourself, run `./gradlew shadowJar` — the output lands in `Plugin/build/libs/AegisAuth.jar`.

## Basic set of features

- AutoLogin for premium players
- TOTP 2FA (Authy, Google Authenticator...) [details](https://github.com/kyngs/LibreLogin/wiki/2FA)
- Session system
- Name validation (including case sensitivity check)
- Automatic data migration for premium players
- Migration of a player's data by using one command
- Geyser (Bedrock) support using [Floodgate](https://github.com/kyngs/LibreLogin/wiki/Floodgate)

## Considerations

- When using on proxy, you need to secure your limbo

## Platforms

- [x] Velocity
- [x] BungeeCord
- [x] Paper

## Upgrading from LibreLogin

Existing installations are migrated automatically: the data folder, the configuration and messages are renamed on the first startup, and the database table is renamed in place without data loss. Note that permission nodes were renamed from `librelogin.*`/`librepremium.*` to `aegisauth.*` — update your permissions accordingly. The staff command is now `/aegisauth` (`/librelogin` still works as an alias).

## References

- check out [reviews](https://www.spigotmc.org/resources/librelogin-authorization-plugin-automatic-login-2fa.101040/reviews) on spigotmc.org  

# Special thanks

- [kyngs](https://github.com/kyngs) - for developing LibreLogin, the plugin this project is forked from
- [Raixo](https://github.com/RAIXOCZ) - for developing the original bungeecord port
- [FastLogin contributors](https://github.com/games647/FastLogin) - for their work, which was used as a base for the
  paper port
- [Fejby](https://github.com/Fejby) - for providing Floodgate test server and helping with testing

# License

AegisAuth is [FOSS](https://en.wikipedia.org/wiki/Free_and_open-source_software), licensed under the Mozilla Public License 2.0.

[Read the license here.](https://github.com/ShadowGamerIND37/AegisAuth/blob/master/LICENSE)

The plugin **is and always will be** completely open-source, so you don't need to worry about malicous copies.
