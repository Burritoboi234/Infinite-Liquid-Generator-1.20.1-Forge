# Infinite Liquid Generator (Minecraft 1.20.1, Forge 47.x, Java 17)

## Get the JAR without installing build tools (GitHub)
1. Create a free account at github.com and a new repository.
2. Unzip the project. Use "Add file > Upload files" and drag in the *contents*
   of the `infiniteliquid` folder, then commit.
3. Hidden folders are often skipped by drag and drop. If `.github` is missing, use
   "Add file > Create new file", name it `.github/workflows/build.yml`, paste in
   that file's contents and commit.
4. Open the **Actions** tab, then "Build mod JAR" (use "Run workflow" if needed).
5. When it turns green, open the run and download **mod-jar**. Unzip it to get
   `infinite_liquid_generator-1.20.1-1.0.0.jar`.
A red run means the build failed. Open the log and copy the first error.

## Install
1. Install Forge 47.x for Minecraft 1.20.1 and start it once.
2. Put the JAR in the `mods` folder (Windows: `%appdata%\.minecraft\mods`,
   macOS: `~/Library/Application Support/minecraft/mods`, Linux: `~/.minecraft/mods`).
3. Launch the Forge profile.

## Rebuild after changing the texture or code
On GitHub, upload the changed file to the same folder and commit; a new run
starts and produces a new JAR. Locally, run the build command again. Either way,
replace the old JAR in `mods` and restart Minecraft.

## Build the .jar on your own computer
This project does not include the Gradle wrapper program (it is a binary file).
Get it from Forge's official kit:

1. Install a Java 17 JDK.
2. From https://files.minecraftforge.net (choose 1.20.1), download the **MDK** and unzip it.
3. Copy these three items from the MDK into this folder:
   `gradlew`, `gradlew.bat`, `gradle/wrapper/gradle-wrapper.jar`
4. Open a terminal in this folder and run
   - Windows: `gradlew.bat build`
   - macOS / Linux: `chmod +x gradlew && ./gradlew build`
5. The mod is `build/libs/infinite_liquid_generator-1.20.1-1.0.0.jar`.
6. Put it in the `mods` folder of a Forge 1.20.1 install. For multiplayer, the
   server and every player need it.

The first build needs internet and can take a while.

**IntelliJ:** File > Open > select this folder, set the Gradle JVM to 17, let it
sync, run `genIntellijRuns`, then use `runClient`.
**Eclipse:** Import > Existing Gradle Project, then run `genEclipseRuns`.

## Using it
Put a filled bucket in *Source* and empty buckets in *Empty*. Every 2 seconds one
filled copy appears in *Output*. Filled buckets do not stack, so take it out to
start the next one. Breaking the block (iron pickaxe or better) drops everything.

## Crafting
    Obsidian  Iron Block   Obsidian
    Bucket    Nether Star  Bucket
    Obsidian  Iron Block   Obsidian

The block is also in the creative Functional Blocks tab. No recipe-book unlock is
included, so craft it by placing the items by hand (or use a recipe viewer).

## What counts as a liquid bucket
The item must be the registered bucket of the fluid it holds. Water, lava and
ordinary modded fluid buckets qualify. Fish buckets, powder snow and tanks do
not. Milk works only if another mod enables Forge's milk fluid.
Hopper automation is not included.

## Custom block texture
1. **Where:** `src/main/resources/assets/infinite_liquid_generator/textures/block/`
2. **Size:** square PNG, 16x16, 32x32 or 64x64.
3. **Name:** `infinite_liquid_generator.png` (all lowercase).
4. **Replace:** overwrite the default file with yours. No Java or JSON edits.
   The image is used on all six sides and on the item icon.
5. **Rebuild:** yes. Run `gradlew build` (`./gradlew build`) again and replace
   the old jar in `mods`, then restart Minecraft.

Save it as a real PNG (renaming a .jpg is not enough). A purple and black block
means the name, folder or image format is wrong.

**Without rebuilding:** make a resource pack containing
`assets/infinite_liquid_generator/textures/block/infinite_liquid_generator.png`
and a `pack.mcmeta` with `{"pack":{"pack_format":15,"description":"My texture"}}`,
put it in `resourcepacks` and enable it (F3+T reloads it).

## GUI texture
`assets/infinite_liquid_generator/textures/gui/infinite_liquid_generator.png`,
256x256. Window is (0,0) 176x166; filled arrow is at (176,0) 24x16.

## In-game test checklist
- [ ] Water, then lava: output appears, source stays, one empty bucket is used
- [ ] Full output: nothing is consumed
- [ ] Shift-click buckets in and out; cod bucket and dirt stay out of the machine
- [ ] Close and reopen; save, quit and reload
- [ ] Crafting recipe works; block drops with contents
- [ ] Dedicated server starts and two players see the same inventory

## Folder structure
```
.github/workflows/build.yml
README.md
build.gradle
gradle.properties
gradle/wrapper/gradle-wrapper.properties
settings.gradle
src/main/java/com/example/infiniteliquid/InfiniteLiquidMod.java
src/main/java/com/example/infiniteliquid/block/InfiniteLiquidGeneratorBlock.java
src/main/java/com/example/infiniteliquid/blockentity/GeneratorInventory.java
src/main/java/com/example/infiniteliquid/blockentity/InfiniteLiquidGeneratorBlockEntity.java
src/main/java/com/example/infiniteliquid/client/ClientSetup.java
src/main/java/com/example/infiniteliquid/client/InfiniteLiquidGeneratorScreen.java
src/main/java/com/example/infiniteliquid/menu/InfiniteLiquidGeneratorMenu.java
src/main/java/com/example/infiniteliquid/registry/ModBlockEntities.java
src/main/java/com/example/infiniteliquid/registry/ModBlocks.java
src/main/java/com/example/infiniteliquid/registry/ModItems.java
src/main/java/com/example/infiniteliquid/registry/ModMenuTypes.java
src/main/resources/META-INF/mods.toml
src/main/resources/assets/infinite_liquid_generator/blockstates/infinite_liquid_generator.json
src/main/resources/assets/infinite_liquid_generator/lang/en_us.json
src/main/resources/assets/infinite_liquid_generator/models/block/infinite_liquid_generator.json
src/main/resources/assets/infinite_liquid_generator/models/item/infinite_liquid_generator.json
src/main/resources/assets/infinite_liquid_generator/textures/block/infinite_liquid_generator.png
src/main/resources/assets/infinite_liquid_generator/textures/gui/infinite_liquid_generator.png
src/main/resources/data/infinite_liquid_generator/loot_tables/blocks/infinite_liquid_generator.json
src/main/resources/data/infinite_liquid_generator/recipes/infinite_liquid_generator.json
src/main/resources/data/minecraft/tags/blocks/mineable/pickaxe.json
src/main/resources/data/minecraft/tags/blocks/needs_iron_tool.json
src/main/resources/pack.mcmeta
```
