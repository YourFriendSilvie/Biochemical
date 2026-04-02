# Biochemical Fabric Mod Guidelines

## Core target

- Target Fabric for Minecraft 26.1.1.
- Keep the mod buildable with the current Gradle/Loom setup before adding optional integrations.
- Prefer a clean, minimal dependency set over speculative libraries.

## Workflow rules

- Use Fabric’s standard Gradle workflow and the workspace files already in the repo.
- Add dependencies only when they are confirmed to work with the target Minecraft version.
- Treat Gradle resolution as the source of truth for whether an API is actually available.
- Keep any optional integrations isolated so the base mod still compiles without them.

## What not to do

- Do not manually install mod libraries into the editor or workspace.
- Do not add APIs that do not have a compatible 26.1.1 release yet.
- Do not keep unresolved integration code in the main build if it breaks compilation.
- Do not assume older Fabric or Minecraft versions are interchangeable with 26.1.1.

## Project direction

- Preserve the composition-aware material system as a core design rule.
- Add UI or recipe integrations only after the base mod is stable.
- Favor small, testable vertical slices over broad scaffolding.
