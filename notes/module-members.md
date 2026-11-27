# Module members — Moon Client 4.1.0

Recovered field/method names for the 64 client modules listed in `maps/modules.json`.
Output: `maps/module-members.json` (`{obfClass: {fields: {obf: real}, methods: {"name+desc": real}}}`).

## Counts

- **64** module classes
- **480** field renames (100% of declared setting fields: `yp/yt/yv/yr/ys/yx/yz/yy/za/yq/yo/yw/yu`)
- **97** method renames
  - 12 × `onEnable` (`dW()V`)
  - 16 × `onDisable` (`disable()V`)
  - 69 × `@Subscribe` handlers, see below

## Field rule

Every setting field is initialised inline with a builder whose first string literal is the setting id
(`yp.bj`, `yt.br`, `yv.bu`, `yr.bo`, `ys.b`, `yz.c`, `yx.a`, `yy.bD`, `za.bG`, `yq.bl`, `yo.bh`).
The id was converted to camelCase: `aim-reach` → `aimReach`, `two-d-box-enabled` → `twoDBoxEnabled`,
`wm-clientname` → `wmClientname`.

`SettingGroup` (`yu`) fields have no id (constructor id is `""`); the group title passed to
`yu.yT().a("...")` was used instead: `"Target Settings"` → `targetSettings`. Titles beginning with a
digit are spelled out to keep a valid identifier: `"2D Box"` → `twoDBox`, `"3D Box Settings"` →
`threeDBoxSettings` (consistent with the `two-d-*` ids used elsewhere in ESP/StorageEsp).

Duplicate names inside one class get a numeric suffix in declaration order. Only `nd` (StorageEsp)
is affected: `uK`/`uU` → `boxSettings`/`boxSettings2`, `uQ`/`uY` → `colorSettings`/`colorSettings2`.
No other class produced a collision.

Sanity check: the mapped count equals the number of fields whose descriptor is one of the setting
types in `features/moon.jsonl` (480/480). Modules with no settings (`le`, `lc`, `nc`, `kt`, `mv`,
`mr`, `jb`, `kv`, `kr`, `ku`) correctly have empty field maps.

## Method rule

Keys are the exact `name + descriptor` strings from `features/moon.jsonl`; no descriptor was edited.
Only methods with direct evidence were renamed.

1. **Lifecycle** — `gj.r(boolean)` (Module.toggle) calls `dW()` on enable and `disable()` on disable
   (`src/gj.java`), so overrides are `onEnable` / `onDisable`.
2. **Event handlers** — only `@Subscribe` handlers whose event class has a recovered name:
   - `et` → `TickEvent` (core.json) → `onTick` (26)
   - `fe` → `PacketEvent` (core.json) → `onPacket` (16)
   - `fb` → `MouseEvent` (core.json) → `onMouse` (1)
   - `ev` → `UpdateEvent` — `wu.a(ev)` maps it to Lua `on_update` → `onUpdate` (14)
   - `eg` → `MoveEvent` — `wu.a(eg)` maps it to Lua `on_move` → `onMove` (2)
   - `fm` → `OverlayRenderEvent` — `wu.b(fm)` maps it to Lua `on_overlay_render` → `onOverlayRender` (6)
   - `dk` → `EffectRenderEvent` — `wu.c(dk)` maps it to Lua `on_effect_render` → `onEffectRender` (4)
   - `gf` → `WorldRenderEvent` (core.json) → `onWorldRender` (0 module handlers)
3. No names were invented for private helpers or for handlers of unnamed events.

### Unnamed events (69 handlers left untouched)

The client `@Subscribe` set contains 138 handlers; 69 are named above. The remaining event classes
have no recovered name in the project maps or client strings, so their handlers stay obfuscated.
Evidence for what they are (publisher context) is recorded here for a later pass:

| Event | Publisher evidence | Likely role |
|---|---|---|
| `ep` | `alv` (EntityPlayerSP) onLivingUpdate, carries `moveForward` | movement input |
| `es` | `bhg.l(...)` (EntityLivingBase travel), yaw + motion | travel / motion |
| `ej` | rotation yaw/pitch before look updates (`iv`, `iw`, `alv`, `bhg`) | rotation / look |
| `ef` | `bhp` head-yaw delta | body/head rotation |
| `em` | `aua` getMouseOver, distance + pointed entity (KillAura/Reach set it) | entity reach |
| `eb` | `akz` attack-key loop, cancelable | attack click |
| `dt` | published by Tickbase modes when a balance tick is due | timer click tick |
| `dx` | `aua` per-entity hitbox expansion (HitBox module) | entity hitbox |
| `fq` | `aua` blindness fog (AntiBlind cancels) | fog |
| `ff` | `ase` S08 player-pos-look handler (NoRotate) | server position/look |
| `eh` | `asf` GameProfile/latency (AntiBot) | player join |
| `ed` | `aru`/`bzo` server join (SessionInformation) | server join |
| `fw`,`fx`,`ga`,`fp`,`fv`,`fs`,`fy` | entity/tile-entity/model render pipelines (`aua`, `ayi`, `awf`, `auj`, `bak`) | render stages |
| `fl`,`el` | HUD layer composite (`nn`) / frame start (`aua`) | HUD/frame render |
| `fh`,`ge` | GUI scale change (`aoh`) / display resize & fullscreen (`akz`) | resize |
| `ea` | `aua.dt(float)` hurt-camera effect | hurt camera |
| `fr`,`gb`,`fi`,`fo`,`fu`,`ft`,`gd`,`ex`,`ey` | GuiIngame overlay sections (boss bar, title, crosshair, achievement, hotbar, chat, item highlight) | overlay parts |
| `fj`,`dy`,`dz`,`dw` | held-item / slot changes (`bnj`, `axp`, `akz`, `aec`) | item/slot |
| `ec`,`ek`,`en` | runTick marker, post-render hook, jump/move guard | misc |
| `ez` | `bcq` keyboard event (KillAura has an empty handler) | key |
| `ds` | `km` constructs it to query strafe direction | strafe helper |
| `dj` | `nl` effect state | effect |
| `eo` | player-state query (`SNEAKING`/`SPRINTING`/`ITEM`) | player state |

## Per-class counts

| Obf | Module | Fields | Methods |
|---|---|---|---|
| `jg` | Sprint | 2 | 3 |
| `mx` | HUD | 62 | 1 |
| `ms` | ClickGUI | 7 | 1 |
| `mq` | Camera | 22 | 2 |
| `mu` | ESP | 69 | 0 |
| `gt` | KillAura | 35 | 5 |
| `ih` | Backtrack | 8 | 5 |
| `ii` | Blink | 6 | 4 |
| `im` | Tickbase | 3 | 1 |
| `lb` | InventoryManager | 10 | 2 |
| `ky` | ChestStealer | 10 | 1 |
| `iz` | Flight | 16 | 1 |
| `je` | Speed | 14 | 1 |
| `gw` | Velocity | 11 | 0 |
| `ij` | Disabler | 5 | 1 |
| `lg` | ScaffoldWalk | 40 | 6 |
| `le` | NoRotate | 0 | 0 |
| `il` | PingSpoof | 2 | 3 |
| `ik` | PacketSniffer | 2 | 1 |
| `mt` | CustomMinecraft | 4 | 4 |
| `jc` | NoSlowDown | 3 | 1 |
| `la` | GuiMove | 3 | 3 |
| `ld` | NoFall | 1 | 1 |
| `lc` | MiddleClickFriends | 0 | 1 |
| `kz` | FastPlace | 1 | 1 |
| `gq` | AutoClicker | 6 | 1 |
| `lj` | ThePit | 3 | 3 |
| `mp` | Animations | 7 | 0 |
| `nf` | TimeChanger | 1 | 2 |
| `kw` | AutoTool | 1 | 4 |
| `gp` | AntiBot | 2 | 3 |
| `nc` | RichPresence | 0 | 2 |
| `ne` | TargetHud | 6 | 1 |
| `nb` | RenderProfiler | 6 | 2 |
| `gu` | Reach | 3 | 1 |
| `gs` | HitBox | 2 | 1 |
| `lk` | Timer | 7 | 0 |
| `ji` | TargetStrafe | 4 | 3 |
| `iy` | AntiVoid | 2 | 1 |
| `na` | Pointers | 13 | 1 |
| `ja` | LongJump | 3 | 1 |
| `jf` | Spider | 1 | 1 |
| `gr` | Criticals | 2 | 1 |
| `kt` | AntiResourceExploit | 0 | 1 |
| `lh` | SessionInformation | 11 | 3 |
| `gx` | WTap | 6 | 0 |
| `mv` | FullBright | 0 | 2 |
| `gv` | Teams | 3 | 0 |
| `mr` | Capes | 0 | 0 |
| `jb` | NoJumpDelay | 0 | 1 |
| `jd` | SafeWalk | 2 | 1 |
| `kv` | AutoRespawn | 0 | 1 |
| `kr` | AntiBlind | 0 | 0 |
| `ku` | AutoPlay | 0 | 1 |
| `mz` | Nametags | 7 | 0 |
| `mw` | Glint | 1 | 0 |
| `my` | ModelModifier | 2 | 2 |
| `ng` | Trajectories | 1 | 0 |
| `li` | SpeedMine | 3 | 1 |
| `ks` | AntiFireball | 2 | 1 |
| `nd` | StorageEsp | 24 | 0 |
| `jh` | Step | 3 | 1 |
| `kx` | BedBreaker | 9 | 5 |
| `lf` | Phase | 1 | 0 |

## Uncertain / judgement calls

- `fm` is named `OverlayRenderEvent` (Lua hook `on_overlay_render`) rather than the common
  `Render2DEvent`; both describe `GuiIngame.renderGameOverlay`. If the project later prefers
  `Render2DEvent`, only the 6 handler names change.
- `ev`/`eg` are named `UpdateEvent`/`MoveEvent` from the client's own Lua hook names, not from an
  existing class map entry.
- `ep`/`es`/`ej`/`ef` are rotation/movement events and are deliberately left unnamed: their exact
  split (silent rotation vs. travel vs. look) is ambiguous and a wrong name would be misleading.
- Modules with no settings still receive `onMouse`/`onDisable` etc.; empty field maps are
  intentional, not missing data.
- Inner module classes (`gt$a` …) were out of scope and are not included.
