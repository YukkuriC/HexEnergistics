# TODO

Mote maps to AE2's AEKey; Mote Nexus maps to the ME network.

## Stage 1

### Basic systems

- MoteIota type
    - ~~KeyIota: AEKey type~~
        - ~~isItem, isFluid, etc.~~
    - ~~BoundPosIota: bound ME Controller dimension & position~~
        - ~~getGrid~~
    - ~~BoundKeyIota: controller + type, ready to interact with world~~
        - general: pass between grids
        - (block) item & fluid: place inside world
            - shrink fluid from world?
        - item:
            - ~~spawn in / take from world as ItemEntity~~
            - dump to / take from container

### arithmetic operators

### individual patterns

### Hexal patterns ref

- `mote/storage/bind` — Bind Storage
- `mote/storage/bind/temp` — Bind Storage - Temporary
- `mote/contained_type/get` — Stocktake Reflection
- `mote/contained/get` — Stocktake Purification
- `mote/storage/remaining_capacity/get` — Capacity Reflection
- `mote/storage/contains` — Containment Distillation
- `mote/make` — Mediafy Item
- `mote/return` — Return Item
- `mote/count/get` — Weighing Purification
- `mote/combine` — Stacking Distillation
- `mote/combinable` — Stacking Distillation II
- `mote/split` — Splitting Gambit
- `mote/storage/get` — Depot Purification
- `mote/storage/set` — Depot Gambit
- `mote/craft` — Craft
- `mote/craft/preview` — Preview Craft
- `mote/villager/level/get` — Seniority Purification
- `mote/trade/get` — Offering Purification
- `mote/trade` — Trade
- `mote/use_on` — Use Item On

## Stage 2 (optional)

- Register media AEKey
- Villager trade integration
