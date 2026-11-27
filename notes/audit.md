# Independent audit — Moon Client 4.1.0 mappings

Audited against a snapshot of the live maps (the member pass was still writing these while
the audit ran):

| file | bytes | md5 |
|---|---|---|
| `mapping-merged.json` | 135690 | `3faf86e5ab8ea63d45a7f3b1ea0c0282` |
| `members-merged.txt` | 562132 | `df14c4f78ff9abc3fb0398f9fed4c181` |

Contents checked: 2,495 class mappings (2,017 `net.minecraft.*`, 478 client), 15,532
member mappings (13,320 methods, 2,212 fields).

Checks performed (all automated unless noted):

- Every `net.minecraft.*` target exists in the MCP 1.8.9 feature set; no invalid
  identifiers; no duplicate targets; no duplicate simple names in a package.
- Superclass/interface comparison against the MCP jar for all 2,017 MC classes
  (24 diffs, all explained: missing Forge interfaces, OptiFine's `GuiScreenOF` base,
  client render interfaces, or the shaded LWJGL `Matrix4f`; see `minecraft.md`).
- Global FQN-order monotonicity over obf→MCP names: 0 inversions.
- Structural match against MCP: every mapped field name exists on the claimed MCP
  class with the same descriptor (0 mismatches); 259 of the 260 MC classes with
  surviving `field_*` names match the claimed MCP class exactly
  (`ccg`/`ClassInheritanceMultiMap` is the one client-modified field name). Every
  mapped method name resolves on the claimed class except the cases below.
- Method/field order alignment within same-descriptor groups: 0 permutations.
- Override consistency across the whole class graph (superclasses + interfaces):
  0 conflicts before and after applying the corrections below.
- Keyword/duplicate/illegal member names: none.
- All 101 module lifecycle methods, the 577 client/module fields and all named module
  inner enums were checked against source setting keys/constructor types; all match.

`corrections.json` key format (flat, as requested):

- `"<obf>"` → class mapping.
- `"<obfClass>.<obfMember>"` → field mapping.
- `"<obfClass>.<obfMember>(<descriptor>)"` → method mapping (descriptor is the
  original obf descriptor, exactly as in `members-merged.txt`).

---

## Corrections (19 entries, 1 class + 18 members)

### 1. `auxx` — missing MC class mapping

**Add `auxx` → `net/minecraft/client/renderer/WorldVertexBufferUploader`.**

`auxx` is unmapped; `minecraft.md` lists `WorldVertexBufferUploader` as one of the 60
MCP classes absent from the jar. It is present:

- `auxx`: super `Object`, `<init>()V`, `draw(WorldRenderer)V` — exactly MCP
  `WorldVertexBufferUploader` (super `Object`, same two methods).
- `auu` (`VertexBufferUploader`) extends `auxx`, has `vertexBuffer:Lbap;`,
  `setVertexBuffer(VertexBuffer)`, `draw(WorldRenderer)` — exactly MCP
  `VertexBufferUploader extends WorldVertexBufferUploader` with the same members.
- This is confirmed by the raw feature file (`features/moon.jsonl`), not just the
  merged map: `auxx.super == java/lang/Object`, `auu.super == auxx`.

This is the only absent-list class with a structural match among the unmapped Moon
classes (checked superclass + full method-descriptor set).

### 2. Enchantment `canApplyAtEnchantingTable` → `canApply` (6 methods)

Moon classes `bgk` (`Enchantment`), `bgp` (`EnchantmentDamage`), `bgr` (`EnchantmentDigging`),
`bgs` (`EnchantmentDurability`), `bha` (`EnchantmentThorns`), `bhb` (`EnchantmentUntouching`).

All six map their single `(ItemStack)Z` method to `canApplyAtEnchantingTable`. That name is
a Forge-only method; the vanilla/MCP method with this descriptor is `canApply`
(`func_92089_a` in `mappings-srg-named.srg`).

Evidence:

- Moon `bgk` has exactly one `(Lbru;)Z` method. Its body is
  `return this.type.canEnchantItem(item.getItem());` — the vanilla `canApply` body.
  Forge's `canApplyAtEnchantingTable(ItemStack)` is a separate method whose body is
  `return this.canApply(stack);`; Moon has no such delegator.
- The subclasses' bodies are the vanilla `canApply` overrides, e.g.
  `bgp`: `item.getItem() instanceof ItemSword || super.C(item)` (vanilla
  `EnchantmentDamage.canApply`), `bgr`: `item.getItem() == Items.shears || super.C(item)`.
- In the Forge MCP jar, `EnchantmentDamage` etc. declare only `canApply` for that
  descriptor (not `canApplyAtEnchantingTable`).
- Consistent with the rest of the jar being vanilla+OptiFine: Moon has no
  `net.minecraftforge.*` classes and its blocks do not implement Forge's
  `IPlantable`/`IShearable` (verified with `javap` on the original jar).

### 3. World / WorldClient / WorldServer weather and related Forge-split methods (10 methods)

Forge's 1.8.9 `World` splits seven vanilla methods into `X()` + `XBody()`; Moon only has
the vanilla method (with the logic), so the `*Body` names taken from the Forge jar are
wrong. The vanilla names are confirmed by `mappings-srg-named.srg`.

| class | obf | descriptor | current | correct | vanilla srg name |
|---|---|---|---|---|---|
| `cfx` World | `PM` | `()V` | `updateWeatherBody` | `updateWeather` | `func_72979_l` |
| `cfx` World | `aDt` | `()V` | `calculateInitialWeatherBody` | `calculateInitialWeather` | `func_72947_a` |
| `cfx` World | `aDo` | `()F` | `getCurrentMoonPhaseFactorBody` | `getCurrentMoonPhaseFactor` | `func_130001_d` |
| `cfx` World | `a` | `(Lbng;Lcbv;)Z` | `canMineBlockBody` | `isBlockModifiable` | `func_175660_a` |
| `cfx` World | `fh` | `(F)Lcer;` | `drawCloudsBody` | `getCloudColour` | `func_72824_f` |
| `cfx` World | `g` | `(Lcbv;Z)Z` | `canBlockFreezeBody` | `canBlockFreeze` | `func_175670_e` |
| `cfx` World | `h` | `(Lcbv;Z)Z` | `canSnowAtBody` | `canSnowAt` | `func_175708_f` |
| `asa` WorldClient | `PM` | `()V` | `updateWeatherBody` | `updateWeather` | override of World |
| `cge` WorldServer | `PM` | `()V` | `updateWeatherBody` | `updateWeather` | override of World |
| `cge` WorldServer | `a` | `(Lbng;Lcbv;)Z` | `canMineBlockBody` | `isBlockModifiable` | override of World |

Why these are vanilla names, not Forge `*Body` names:

- Moon's `World` has exactly **one** method for each pair. Forge's `World` has both the
  vanilla method (which delegates) and the `*Body` hook. E.g. Forge
  `World.updateWeather()` is just `provider.updateWeather()`, while
  `World.updateWeatherBody()` contains the rain/thunder logic. `cfx.PM()` contains the
  rain/thunder logic, so under vanilla naming it is `updateWeather`; the delegator is
  absent, as is `WorldProvider.updateWeather`/`canMineBlock` in `cfz`.
- `asa.PM()` is empty — exactly MCP `WorldClient.updateWeather()` (`return;`), and MCP
  `WorldClient` has no `updateWeatherBody`.
- `cge.PM()` has the server packet logic (`isRaining`, `super.PM()`, S2B change-game-state
  packets) — exactly MCP `WorldServer.updateWeather()`.
- `cfx.a(EntityPlayer,BlockPos)` is `return true;` — the vanilla `World.isBlockModifiable`
  stub; `cge.a(...)` is `!mcServer.isBlockProtected(...) && worldBorder.contains(...)`,
  the vanilla `WorldServer.isBlockModifiable` override. Forge instead puts those bodies
  in `canMineBlockBody` and makes `isBlockModifiable` call `WorldProvider.canMineBlock`
  (Moon's `WorldProvider` has no `canMineBlock`).
- `cfx.fh(F)Vec3` computes cloud colour (uses `getCelestialAngle`, rain strength, biome
  temperature); `cfx.fi(F)Vec3` is the fog colour — so `fh` is `getCloudColour`, not the
  Forge `drawCloudsBody` wrapper.
- Moon contains OptiFine (e.g. `azw` is OptiFine's `TextureMap`, `ayj` is OptiFine's
  `LayerArmorBase`). OptiFine/FML compatibility strings (`fml.skipFirstTextureLoad`,
  `.fml.client.SplashProgress`) come from OptiFine's shared source; there are no
  `net.minecraftforge` classes in the jar. Where Moon genuinely has an OptiFine method
  *in addition to* the vanilla one (`getTextureExtry` + `getAtlasSprite`,
  `getArmorModelHook` + `getArmorModel`), those names were left alone.

### 4. `akz` (Minecraft) thread checks (2 methods)

| key | current | correct |
|---|---|---|
| `akz.JJ()Z` | `isCallingFromMinecraftThread` | `isCallingFromMainThread` |
| `akz.JK()Z` | *(unmapped)* | `isCallingFromMinecraftThread` |

Evidence:

- `akz.JK()` body is `Thread.currentThread() == this.mcThread` — the MCP
  `Minecraft.isCallingFromMinecraftThread()` implementation. It is the method that
  implements `cdd.JK()`, and `cdd` (`net/minecraft/util/IThreadListener`) maps `JK` to
  `isCallingFromMinecraftThread`. It is called from `btw` (PacketThreadUtil) and `cge`.
- `akz.JJ()` body is `this.mainThread == Thread.currentThread()`, using the client-added
  `mainThread` field (MCP `Minecraft` only has `mcThread`). It is called nowhere in
  `src/`. Keeping the MCP name on `JJ` both mislabels a client-only method and leaves the
  real interface implementation as `JK`, which breaks the `IThreadListener` contract after
  remapping (the interface method is renamed, the implementation is not).

`isCallingFromMainThread` is a descriptive name for the client-only method; it is the only
invented name in this file. If an invented name is unwanted, drop `JJ`'s mapping rather
than leaving it as `isCallingFromMinecraftThread`.

---

## Suspicious but unproven (not changed)

1. **`abe` = `GuiUtil`.** The class is a file/date/notification helper (opens files on a
   "Moon File Opener" thread, formats relative dates, sends notifications); it has no GUI
   geometry/text helpers. `FileUtil`/`DateUtil`/`Util` would fit better, but there is no
   hard contradiction and no ground-truth name.
2. **`gq:eC` and `gt:fn` = `doubleValue`.** Both are `BooleanSetting`s for the
   "Double clicks" option (key `double`). The name reads like a numeric value and is the
   only module field not derived from its setting key; likely should be `doubleClicks`.
   Left alone because the original source name is unrecoverable and the name is legal.
3. **Duplicate display-name groups.** `mx:tp` (`Pit Event Tracker` group) became
   `pitEventTracker2` because `mx:tk` (the `pit-event-tracker` boolean) already took
   `pitEventTracker`; `nd:uK/uU` are two "Box Settings" groups (`boxSettings`,
   `boxSettings2`) and `nd:uQ/uY` two "Color Settings" groups (`colorSettings`,
   `colorSettings2`). The `2` suffixes are generated disambiguators. `uK`'s children are
   `two-d-box-*` (probably `twoDBoxSettings`) and `uU`'s are `box-*` (probably
   `boxSettings`); if these are renamed, both the field and its getter/setter references
   must move together. Not corrected: any replacement name is a guess.
4. **`bho:adA()Lbzl;` = `getTeam`.** `bho` (`EntityLiving`) declares an override identical
   to `bhp` (`EntityLivingBase.getTeam`), but MCP `EntityLiving` does not declare it. It is
   a valid override (probably client-added), so the name is not wrong, only unusual.
5. **`aoh` = `GuiVideoSettings` has super `ctj` (unmapped), not `GuiScreen`.** `ctj` is a
   `GuiScreen` subclass (`<init>`, `initGui`-style methods), i.e. OptiFine's
   `GuiScreenOF`. `aoh`'s `parentGuiScreen`, `screenTitle`, `guiGameSettings`,
   `videoOptions` match MCP `GuiVideoSettings` exactly, so the mapping is right; `ctj`
   itself is just unmapped.
6. **Two `Profiler` simple names.** `pr` (default package, client render profiler used by
   the `RenderProfiler` module) and `bza` (`net/minecraft/profiler/Profiler`) are distinct
   classes with the same simple name. Legal but confusing; no rename proposed.
7. **`mu$b` = `ESP$b`.** Inner enum (`NORMAL`, `STATIC`) that is not referenced in
   `ESP.java`; name unknown. This is a missing name, not a wrong one.
8. **`bza` vs the candidates file.** `minecraft-candidates.json` scores
   `net/minecraft/client/Minecraft` above `Profiler` for `bza`; that is string-overlap
   noise (Minecraft contains profiler sections). `bza` has the full Profiler API
   (`startSection`, `endSection`, `endStartSection`, …), so it is correctly `Profiler`.
9. **Already-known anchors re-checked and still correct:** `cbv` = `BlockPos` (extends
   `Vec3i`, `(III)`, `(DDD)`, long packing, 30,000,000 limits), `cer` = `Vec3`
   (`xCoord/yCoord/zCoord` doubles), `ces` = `Vec3i`, `aiz` = `BlockSoulSand`
   (motion ×0.4; `aiw` has `slipperiness = 0.8F` = `BlockSlime`), `btx` =
   `PingResponseHandler` (`MC|PingHost`, `legacy_query`, `NetworkSystem` ctor).
10. **OptiFine-only member names left alone:** `getTextureExtry`, `setTextureEntry`,
    `hasCustomLoader`, `getArmorModelHook`, `preDrawBatch`, `renderTileEntityFast`,
    `getSkinMap`, `isColorDisabled`, `getRenderBoundingBox`, `getResourceInputStream`.
    Each has no vanilla method with the same descriptor and Moon contains the
    OptiFine classes that define them (`cak` is referenced as `optifine.Config`); they are
    treated as genuine OptiFine hooks, not Forge leftovers.
11. **`members-merged.txt` is a moving target.** The parallel member pass rewrote it
    several times during this audit (15,468 → 15,532 lines). The corrections above were
    re-verified against the final snapshot hash in the table; re-check before applying if
    the file changed again.
