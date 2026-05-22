# 6-Faction System Implementation Guide

## Overview
The mod now includes 6 separate country factions with alliance logic:
- **Allied Faction:** USA, Britain, Soviet (allied with each other)
- **Axis Faction:** Germany, Italy, Japan (allied with each other)

## New Files Added

### Entity Classes
1. **EnumFactions.java** - Enum with all 6 factions and alliance logic
2. **EntityFactionSoldier.java** - Base class for all faction soldiers
3. **EntityUSA.java** - USA faction soldier
4. **EntityBritain.java** - Britain faction soldier
5. **EntitySoviet.java** - Soviet faction soldier
6. **EntityGermany.java** - Germany faction soldier
7. **EntityItaly.java** - Italy faction soldier
8. **EntityJapan.java** - Japan faction soldier

### Rendering
1. **RenderFactionSoldier.java** - Faction-aware renderer that loads appropriate skins

### Storage
1. **StorageHelper.java** - Helper class for managing player/entity faction data

## Texture Files
Create PNG files (64x64 or 64x32) for each faction:
- `src/main/resources/assets/magistumod/textures/entity/usa.png`
- `src/main/resources/assets/magistumod/textures/entity/britain.png`
- `src/main/resources/assets/magistumod/textures/entity/soviet.png`
- `src/main/resources/assets/magistumod/textures/entity/germany.png`
- `src/main/resources/assets/magistumod/textures/entity/italy.png`
- `src/main/resources/assets/magistumod/textures/entity/japan.png`

## Entity Registration
You need to register the 6 new entities in your Main.java or ModEntityRegistry.java file:

```java
// USA Faction
FMLInterModComms.sendMessage("minecraft", "register-entity", new EntityEntryBuilder()
    .entity(EntityUSA.class)
    .name("usa")
    .id(1)
    .tracker(80, 3, true)
    .build());

// Britain Faction
FMLInterModComms.sendMessage("minecraft", "register-entity", new EntityEntryBuilder()
    .entity(EntityBritain.class)
    .name("britain")
    .id(2)
    .tracker(80, 3, true)
    .build());

// Soviet Faction
FMLInterModComms.sendMessage("minecraft", "register-entity", new EntityEntryBuilder()
    .entity(EntitySoviet.class)
    .name("soviet")
    .id(3)
    .tracker(80, 3, true)
    .build());

// Germany Faction
FMLInterModComms.sendMessage("minecraft", "register-entity", new EntityEntryBuilder()
    .entity(EntityGermany.class)
    .name("germany")
    .id(4)
    .tracker(80, 3, true)
    .build());

// Italy Faction
FMLInterModComms.sendMessage("minecraft", "register-entity", new EntityEntryBuilder()
    .entity(EntityItaly.class)
    .name("italy")
    .id(5)
    .tracker(80, 3, true)
    .build());

// Japan Faction
FMLInterModComms.sendMessage("minecraft", "register-entity", new EntityEntryBuilder()
    .entity(EntityJapan.class)
    .name("japan")
    .id(6)
    .tracker(80, 3, true)
    .build());
```

## Entity IDs
The mobs will have the following registry names (can be spawned with these IDs):
- magistumod:usa
- magistumod:britain
- magistumod:soviet
- magistumod:germany
- magistumod:italy
- magistumod:japan

## Faction Behavior
- **Allied soldiers** will NOT attack each other and will cooperate
- **Axis soldiers** will NOT attack each other and will cooperate
- **Allied soldiers** WILL attack Axis soldiers
- **Axis soldiers** WILL attack Allied soldiers
- All soldiers will attack hostile monsters

## Key Methods in EnumFactions
- `getFaction(String s)` - Get faction from string
- `isAlliedWith(EnumFactions other)` - Check if allied with another faction
- `isAlliedFaction()` - Check if is Allied (USA, Britain, Soviet)
- `isAxisFaction()` - Check if is Axis (Germany, Italy, Japan)

## Next Steps
1. Replace texture placeholder files (.txt) with actual PNG textures (64x64 or 64x32)
2. Update entity registry to register the 6 new entity types
3. Update client-side rendering registry to register RenderFactionSoldier
4. Test spawning each faction and verify they attack correctly
