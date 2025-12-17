![VoidSpawn](https://www.spigotmc.org/attachments/voidspawn-png.135493/)

VoidSpawn [![CircleCI](https://circleci.com/gh/endercrest/VoidSpawn.svg?style=svg)](https://circleci.com/gh/endercrest/VoidSpawn)
=========
VoidSpawn is an easy-to-use plugin built for Bukkit & Spigot where the player is teleported to a spawn upon entering the void.  

* Teleports players upon entering the void.
* Supports multiple types of teleportation types.
* Multi-World support
* Saves players from death.

Requirements
------
* Java 21+
* Paper MC 1.21.3+ or Folia 1.21.8+ (Automatically detects server type)
* ~~uSkyBlock 2.7.5 (Optional) - Adds additional features.~~ (See https://github.com/endercrest/VoidSpawn/issues/107)
* BentoBox 2.5.4 (Optional) - Adds additional features.
* SuperiorSkyblock2 2024.3 (Optional) - Adds additional features.

VoidSpawn 1.17.0 and above only supports MC/Spigot 1.13 and above. For MC/Spigot versions below,
there are unsupported versions under the releases tab.

**Note:** This version supports both Paper and Folia! The plugin automatically detects the server type and uses the appropriate APIs.

Compiling
------
Requires **Gradle 8.5+** & **Git**

Begin by cloning the repository.
```
git clone https://github.com/endercrest/VoidSpawn.git
```
Navigate to created directory
```
cd VoidSpawn
```
Next, Compile the project.
```
./gradlew build
```
Or on Windows:
```
.\gradlew.bat build
```

Contributing
------
Feel free to make contributions to the repository. When making
pull-requests, I ask that you aim at the develop branch where all 
pre-release development goes. 

Installation/Setup
------
VoidSpawn requires a working version of [Spigot](http://www.spigotmc.org/)
or [Bukkit](https://bukkit.org/) to be installed and setup. Once a Spigot
or Bukkit server is setup, drop VoidSpawn.jar into the plugins folder of
the server then restart the server. For details on how to use the plugin
in-game, head over to the VoidSpawn resource page on
[SpigotMC](https://www.spigotmc.org/resources/voidspawn.19350/).

Reporting Issues
------
Run into an issue? Please use the issue tracker provided by GitHub.
Issues will hopefully be resolved as soon a possible.
