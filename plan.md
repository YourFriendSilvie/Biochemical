# Biochemical Mod Roadmap

## Project framing

**Biochemical** is a Fabric-based Minecraft mod focused on science-flavored survival, material transformation, and automation.

The long-term fantasy is not just "survive Minecraft with extra items." It is:

- understand matter as a resource
- transform biomass and minerals through chemistry-inspired processes
- automate those processes into repeatable production chains
- progress toward advanced infrastructure and late-game objectives

The mod should feel like a coherent extension of Minecraft survival, not a separate game layered on top of it.

## Confirmed direction

- **Target platform:** Minecraft mod, Fabric 26.1.1
- **Scope strategy:** preserve the full long-term fantasy, but ship it through small vertical slices
- **Multiplayer stance:** single-player first in design assumptions; multiplayer compatibility can come later if it does not distort core systems
- **First-playable scope:** one biome/theme set, one processing chain, one early progression loop
- **Chemistry direction:** keep composition-aware items and processing as a core foundation
- **Realism target:** science-inspired and readable, but simplified to fit Minecraft pacing and UI

## Design pillars

### 1. Matter transformation is the core fantasy

Resources should feel like materials with structure, not just loot tiers. Biomass, fluids, and minerals should retain identity through harvesting, processing, and crafting.

### 2. Minecraft-first readability

The mod should respect Minecraft conventions: compact UI, clear item progression, block-based machines, and intuitive recipes. Science depth should be layered in without making the game feel like a lab simulator.

### 3. Survival through processing

The player should move from raw gathering to stable production. Early progress comes from collecting materials; mid-game progress comes from processing them into useful intermediates; late-game progress comes from automation.

### 4. Ecology with grounded flavor

The mod’s plants, resources, and biome ideas should evoke a plausible ecology inspired by Washington-derived environmental logic, while still fitting Minecraft’s stylized world.

### 5. Automation supports progression

Machines should exist to deepen the material fantasy and to support an eventual high-tier objective. The automation layer should never feel detached from the survival and resource layer.

## Core player loop

### Early game

- explore the starting area or biome theme
- harvest biomass, water, and basic mineral resources
- collect composition-aware materials
- craft the first tools and simple processing blocks
- stabilize basic survival and resource intake

### Mid game

- build repeatable production chains
- introduce machines for separation, extraction, storage, and transport
- refine biomass into fuels or intermediate compounds
- use automation to reduce survival friction and increase throughput

### Late game

- refine advanced materials and fuels
- build industrial infrastructure at scale
- assemble powerful progression blocks or endgame systems
- unlock the mod’s long-term objective

## Simulation model

### Items and composition

The current composition system should remain foundational.

That means:

- items can carry composition data
- harvested materials preserve meaningful identity
- stacks merge by compatible item and composition state
- crafting and processing should transform matter rather than simply swap item IDs

The UI may present simplified categories, but those categories should sit on top of composition-aware logic rather than replace it.

### Harvesting and processing

Plants, blocks, and resources should be designed around a harvest-to-process pipeline.

Key goals:

- meaningful drops from biomass and resource nodes
- processing blocks that change material state
- recipes that care about material identity and composition
- progression from raw matter to useful intermediates

### Ecology and growth

Plants should not only differ cosmetically. Species, maturity, and seasonal state should affect what can be harvested and what composition is present.

Key ecological goals:

- seasonal or growth-state differences
- harvest output tied to plant data
- future support for dynamic growth systems
- modular plant data so new species can be added without bespoke logic every time

### Energy and fuels

Energy progression should follow a believable Minecraft-friendly ladder:

- biomass and food as early resources
- processed biofuels or chemical intermediates in mid game
- larger industrial power systems later

The goal is not strict scientific simulation. The goal is to make matter conversion and industrial scaling feel grounded.

## World and setting

### World basis

The mod can use an alien-leaning ecological theme while still drawing from familiar earth science logic.

This gives the project three strengths:

- grounded research inputs
- stylized Minecraft presentation
- a lore reason for recognizable-but-not-identical ecosystems

### Biomes and resources

Biomes or themed regions should be generated from coherent rules rather than decorative noise alone.

The first playable only needs one thematic biome or one tightly defined resource set, but it should already demonstrate:

- readable terrain or region identity
- a coherent plant/resource community
- meaningful resource constraints
- at least one compact harvest-to-process-to-automation chain

## First playable target

The first playable should stay deliberately narrow.

### Must include

- one biome or region theme
- one composition-aware biomass resource chain
- one early processing block or machine
- one simple automation loop
- one early milestone that points toward the larger industrial fantasy
- clear survival value for the player

### Must not include yet

- broad world overhaul systems
- large numbers of biomes
- complex chemistry coverage
- full automation networks
- multiplayer-specific architecture decisions that would slow the first playable

## Technical implementation strategy

### Systems to preserve and build on

- composition-aware items
- runtime effective composition snapshots on items
- stack merging by item identity plus compatible composition/resource sets
- harvest contracts for plants and resources
- season or growth foundations if already present

These systems already support the intended material-heavy direction and should be refined, not discarded.

### Architecture direction to favor

The next technical steps should keep a clear separation between:

1. plant or resource state
2. geometry or block state
3. material and composition calculation
4. harvest and inventory output
5. machine processing and transformation

That separation will make the mod easier to grow without turning harvesting, ecology, and automation into one tangled system.

### Fabric implementation areas

- mod initializer and registration
- item and block registration
- composition-aware item data
- custom resources and machine blocks
- simple screen or HUD support for material data
- world generation or biome hooks if needed later
- save/load of machine and item state through standard Minecraft systems

## Production roadmap

### Phase A - Foundation and planning

- lock the mod’s first biome/theme and first resource chain
- define how much chemistry detail should be visible to the player early on
- keep the composition system as a gameplay commitment
- document the boundaries for harvesting, ecology, and automation

### Phase B - Vertical slice

- one themed biome or resource region
- one composition-aware biomass resource
- one processing block
- one small automation loop
- one simple progression milestone

### Phase C - Systems expansion

- add more plants or resource sources
- expand the ecology model and growth behavior
- add mining or resource extraction chains
- add broader energy and transport systems

### Phase D - Industrial depth

- more machines
- more recipes and transformations
- more advanced materials and fuels
- deeper automation pathways

### Phase E - Endgame and polish

- late-game progression objective
- balance pass
- onboarding and UX refinement
- performance and compatibility cleanup

## Risks and scope controls

- chemistry can become unreadable if UI and progression are not staged carefully
- procedural world features, survival systems, and automation together can grow quickly in complexity
- dynamic growth for plants is a major future feature and should not block the first playable
- realism should serve gameplay, not dominate it
- every new system should support the core fantasy of transforming matter

## Immediate planning priorities

1. Lock the first resource chain and the first processing block.
2. Decide how much composition detail is visible in early UI.
3. Define the first automation loop around biomass processing.
4. Keep the first biome or theme small enough to finish.
5. Make sure future plant growth and resource expansion can plug into the same data model.

## Notes

- Favor composition-aware crafting over replacing materials with broad abstract loot categories.
- Keep the first playable intentionally narrow and finishable.
- Use the mod’s science flavor to justify deeper resource logic without losing Minecraft’s readability.
- Preserve material continuity, but simplify aggressively when realism stops helping the player.
