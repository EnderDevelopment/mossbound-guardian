# Mossbound Guardian Minecraft Plugin

Mossbound Guardian is a Minecraft plugin for Paper that turns an existing iron golem into a named mossy stone guardian when a player interacts with it while holding a stone-related item, then makes the guardian target the nearest player after a qualifying player attack.

## Install

1. Use Java 21 or newer.
2. Run a Paper Minecraft 1.21.11 server.
3. Download or build the plugin JAR.
4. Place the JAR in the server's `plugins` folder.
5. Start or restart the server.
6. Confirm that `MossyStoneGolemPlugin` loads successfully.

To build from source:

1. Install Maven and Java 21.
2. Run `mvn package` in the project directory.
3. Copy the generated `target/plugin.jar` file into the server's `plugins` folder.
4. Restart the server.

## Use

1. Spawn or locate an iron golem.
2. Hold an item whose material name contains `STONE`, such as a stone pickaxe, stone sword, or stone block.
3. Right-click the iron golem.
4. The golem is renamed `Mossy Stone Golem`, its name becomes visible, and it is marked as player-created.
5. While holding a stone-related item, have a player damage the named golem.
6. The golem selects the nearest player in its world as its target and attacks according to normal iron golem behavior.

The plugin does not provide a command, configuration file, permission system, or automatic golem spawning. A qualifying item is identified by its Minecraft material name containing `STONE`.

---

More Minecraft plugin projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/204cd91e-0425-4a0a-a7d3-81f057d841af?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=204cd91e-0425-4a0a-a7d3-81f057d841af
