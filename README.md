# Biochemical

Fabric 26.1.1 mod scaffold for the Biochemical project.

The current playable slice is the front end of a **biorefinery pipeline**:

- **Wood Yard:** strip logs for species-specific bark, then process biomass through **Shredder -> Coarse Biomass -> Dryer -> Dry Biomass -> Miller -> Wood Flour**
- **Fractionation:** feed **Wood Flour** into the **Fractionation Reactor** to split it into **Cellulose Fiber**, **Hemicellulose Pulp**, **Lignin Resin**, and **Biomass Extractives**
- **Leftovers outlet:** load **Biomass Extractives** into the **Pyrolysis Retort**, ignite it, and collect **Biochar**

## Layout

- Main entrypoint: `src/main/java/com/yourfriendsilver/biochemical/BiochemicalMod.java`
- Client entrypoint: `src/main/java/com/yourfriendsilver/biochemical/client/BiochemicalClient.java`
- Mod metadata: `src/main/resources/fabric.mod.json`
- Mixin config: `src/main/resources/biochemical.mixins.json`

## Setup

- Install JDK 25
- Open the project as a Gradle project in your IDE
- Update `gradle.properties` if you want different mod or artifact coordinates

## Next Step

Expand the downstream refinery with dedicated conversion machines for furfural, ethanol, hydrodeoxygenation, and later gas or liquid-fuel synthesis.
