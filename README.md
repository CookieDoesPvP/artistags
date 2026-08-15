# ArisTags

ArisTags is a commissioned Minecraft Bukkit/Spigot plugin developed in 2018 to provide players with selectable, customisable tags displayed alongside their names in chat.

Players can use an in-game inventory interface to view available tags, see which tags they have unlocked, and select the tag they want to display.

## Project history

This plugin was originally developed as a commissioned piece in 2018, before I used Git/GitHub for version control.

This repository was created retrospectively from the surviving source code, so the Git history does not represent the project's original development timeline.

## Features

* **Custom player chat tags**
  Selected tags are inserted into the server's chat format using a configurable `{TAG}` placeholder.

* **In-game tag selection GUI**
  The `/tags` command opens a custom inventory interface allowing players to browse and select available tags.

* **Permission-based tag unlocking**
  Individual tags can be restricted using permissions in the format `artistags.<id>`.

* **Locked / unlocked status display**
  The tag selection interface visually indicates whether each tag is available to the player.

* **Persistent player selections**
  The selected tag is stored against the player's UUID, allowing their choice to persist between sessions.

* **Configurable tags**
  Tag display text is loaded from the plugin configuration rather than being hard-coded into the plugin.

* **Minecraft colour code support**
  Configured tag text supports Bukkit-style `&` colour codes.

## How it works

Players run:

`/tags`

This opens a 54-slot inventory-based menu containing configured tags.

Each tag is associated with a permission:

`artistags.<tag number>`

Tags for which the player has permission are displayed as **UNLOCKED**, while inaccessible tags are shown as **LOCKED**.

When a player selects an unlocked tag, its ID is saved against their UUID in the plugin configuration.

The selected tag is then retrieved whenever the player sends a chat message and replaces the `{TAG}` placeholder in the server's configured chat format.

## Technologies

* Java
* Bukkit / Spigot API
* Bukkit event system
* Bukkit inventory GUI
* YAML configuration
* Permission-based access control

## Source note

The included `ItemBuilder` utility was written by **NonameSL** and retains the original attribution contained within the source.

## Compatibility

> **Note:** This project was developed against Bukkit/Spigot APIs in use around 2018. It is retained as a historical portfolio project and may require modification to run against current Minecraft server versions.
