# Core framework — Moon Client 4.1.0

All classes are in the default package. Evidence is from the decompiled `src/`.

## Client lifecycle

`Start.main` → `aps.main` (adds `--version moon4 --accessToken 0 …`) → `ph.a(aps.class, args)`
(macOS only: relaunches JVM with `-XstartOnFirstThread`, env `MOON_RELAUNCHED_ON_FIRST_THREAD`)
→ parses vanilla options → `new ai(config).run()`.

`ai extends akz` (Minecraft):
- `aL()` (pre-init hook) logs `"Starting up Moon Client"`.
- `aM()` (post-init hook) calls `new ah().ag()`; `akz.cy("Post startup")` follows.
- `akz.IQ()` (shutdown) calls `ah.aJ().ah()` before `glfw destroy`.

`ah` (`MoonClient`): singleton field `aH`, `startTime`; logger tag `"Moon Client"`.

`ah.ag()` — startup:
1. `new uf()` (bitmap font "skeet"), `new up()` (MSDF font provider).
2. `this.aJ = new dg<>()` (event bus), `subscribe(new acv())` (recreates `RenderGlobal` on world change).
3. `new ag().ae()` — the real initializer, all of it inside `akz.Iy().h(runnable)` (main-thread queue).

`ah.ah()` — shutdown/save (called from `akz.IQ()`): accounts, modules, friends, targets,
scripts, global settings, HUD widget files under `<data>/hud`.

`ag.ae()` (inside `akz.Iy().h(...)`, wrapped in `try/catch (Throwable)` → `client/init` logger):
- data dir `new File("Moon 4.0")`
- services created in order: `gm`, `bv`, `bo`, `pt`, `al` (twice — second instance replaces the first), `am` + `load()`, `zb` + load, `nl` (effects) + subscribe
- registers 64 modules (lines 43–109); `ms`/`mx` are kept as variables for defaults
- `nu` ESP/StorageESP renderer with `mu` and `nd`, subscribed and stored
- HUD element list `mx.tA` + `or`/`ou`/`ot`/`os`, each subscribed; HUD widget files loaded from `<data>/hud`
- for every module: `yA()` (reflect settings) and `bo.a(module)` (register bindable)
- injects `yr.bo("individual-module-color") … .g(new mo(mx)).e(new mn(mx, arraylist))` into every module (lines 145–149)
- defaults on first launch (no `modules.json`): ClickGUI (ms) key 54, input `KEYBOARD`, press `PRESS`, HUD (mx) enabled
- Discord RPC (`adm`), `vq` scripts, `go` module storage (loads `modules.json`)
- ClickGui screen `aac`; commands registered (`bind/toggle/config/friend/target/hide/vclip/hclip/script/ign/profiler`)
- `dc` config manager + scan, `gh` friends + subscribe + load, `zl` targets + load
- `pb` notifications, `pa` notification renderer, `vn` channel + subscribe, 4-thread executor
- `pt.init()` + subscribe, `acq` + subscribe, occlusion-culler thread

## `ah` (MoonClient) fields

| Obf | Type | Role |
|---|---|---|
| `aJ` | `EventBus<di>` (`dg`) | global event bus (`aj()`) |
| `aK` | `gm` | module manager (`ak()`) |
| `aL` | `go` | module storage / `modules.json` (`al()`) |
| `aM` | `bv` | command manager (`am()`) |
| `aN` | `bo` | bindable registry (`an()`) |
| `aO` | `uf` | bitmap font registry (`ao()`) |
| `aP` | `up` | MSDF font provider (`ap()`) |
| `aQ` | `pt` | per-frame entity render-bounds pass (`aq()`) |
| `aR` | `dc` | named-config manager (`ar()`) |
| `aS` | `gh` | friends (`as()`) |
| `aT` | `zl` | targets (`at()`) |
| `aU` | `File` | data folder (`au()`) |
| `aV` | `ExecutorService` | 4-thread pool (`av()`) |
| `aW` | `acq` | BPS + 1s packet-rate stats (`aw()`) |
| `aX` | `al` | account list (`ax()`) |
| `aY` | `am` | account storage (`ay()`) |
| `aZ` | `vq` | script manager (`az()`) |
| `ba` | `adm` | Discord RPC (`aA()`) |
| `bb` | `aw` | alt-manager screen (`aB()`, GUI) |
| `bc` | `pb` | notifications (`aC()`) |
| `bd` | `aj` | current account (`aE()`) |
| `be` | `nu` | ESP render ticker (`aF()`, "Moon Entity Ticking") |
| `bf` | `zb` | global settings / `settings.json` (`aG()`) |
| `bg` | `nl` | blur/effects state (`aH()`) |
| `bh` | `vn` | `rewound:` channel handler (`aI()`) |

## Module system

`gj extends yl implements bq` — `Module`:
- ctor `(name, fancyName, description, gk)`, suffix, 300 ms `adc` hover animation.
- `r(boolean)` toggles: publishes `dq`, calls `dW()`/`disable()`, subscribes/unsubscribes the module
  and the active `ModeSetting`'s mode object (`yx` values implement `yj.mode()`).
- `s(boolean)` hidden flag → publishes `do`; `ag(String)` suffix → `dr`.
- `aO()` / `a(JsonObject, boolean restoreBinds)` persist `name,state,hidden,key,inputSource,pressType,settings[]`.
- `bO/bP/bQ/bR` implement `bq` (`int key`, `br`, `bs`, trigger).

`gm` (`ModuleManager`) wraps one `gn`: add/remove, by name (`ah`, lowercased), by class (`f`),
list by category, `ee()` registry, `ef()` ClassToInstanceMap.

`gn` (`ModuleRegistry`): `Map<String,gj>` + `MutableClassToInstanceMap`; `wu` (script modules)
are intentionally not added to the class map (duplicate class).

`gk` (`ModuleCategory`): `COMBAT/MOVEMENT/PLAYER/EXPLOIT/VISUAL/SCRIPTS` with display names and icon codes.

`bq` (`Bindable`) + `bo` (`BindableManager`): registry of bindables; `bp` subscribes to
`fa`/`fb` and matches `br.KEYBOARD/MOUSE`, `bs.PRESS/HOLD`, then calls `bR()` (toggle).
`bs` carries `@by(cl={"press","hold"})`.

## Setting system

`yl` (`SettingContainer`, logger `settings/container`) — `yA()` reflects over declared fields and
collects every `yk`; `bg(id)` lookup; `yB()` list. Extended by `gj` and `zi`.

`yk<T>` (`Setting`): id `bG()`, value `ci()`, display name, `yn` type, change listener `yi`
(`BiConsumer<old,new>`), visibility `Supplier<Boolean>`, description, `yu` parent group,
`qL()` = visible when parent group visible and predicate true. Each concrete type has a static
builder returning an inner `*.a` class (display/default, listener, visibility, description) and a
terminal method (`yK`, `yM`, `yO`, `yS`, `yY`, `zd`, `zh`, `zi`, `zj`, `yU`).

| Obf | Type | `yn` |
|---|---|---|
| `yp` | BooleanSetting | BOOLEAN |
| `yt` | FloatSetting | FLOAT (min/max/step) |
| `yv` | IntegerSetting | INTEGER (min/max/step) |
| `yr` | ColorSetting | COLOR (ARGB int) |
| `ys` | EnumSetting | ENUM |
| `yx` | ModeSetting | MODE (enum implementing `yj`, auto (un)subscribes mode objects) |
| `yz` | MultiSelectSetting | MULTIPLE_CHOICE (`Map<Enum,Boolean>`) |
| `yy` | ModularListSetting | MODULAR_LIST (mutable string list + selected value) |
| `za` | StringSetting | STRING |
| `yq` | ButtonSetting | BUTTON (`Void`, action) |
| `yo` | BezierSetting | BEZIER (begin/end/points) |
| `yw` | InventoryLayoutSetting | INVENTORY_LAYOUT (36 slots) |
| `yu` | SettingGroup | GROUP (sets children's parent + marks advanced) |
| `zr` | EnumSettingComponent | ImGui combo widget for `ys` (implements `zn`) |

Serialization is per setting: `yt()` → `{"name": id, "value": …}`; `b(JsonObject)` loads.
`gj.aO()` nests those in `"settings"`. `yi` maps to `SettingChangeListener`.

`mo` / `mn` are per-module helpers used only by the injected `individual-module-color` setting:
- `mo implements Supplier<Boolean>` → `HUD.al-enabled && HUD colour mode == INDIVIDUAL`.
- `mn implements yi<Integer>` → on change calls `mx.a(or)` → `or.rm().clear()`, i.e. drops the
  cached per-module arraylist colours.

## Persistence / config

- `zb` (`GlobalSettings`) — `<data>/settings.json`; sections `zj` theme (accent), `zf` effects,
  `zg` general (`apply-config-theme`), `zh` inventory layout. `zi` (`SettingsSection`) extends `yl`,
  keeps defaults for reset (`si`/`zG`), headings, id/display/description/icon. JSON shape
  `{"sections":{...},"active-config":"name"}`. `zl()` returns only appearance sections
  (theme+effects). Migrates old module-embedded globals via `zd`.
- `dc` (`ConfigManager`) — `<data>/configs/*.json`; `db` (`Config`) holds `name/modules[]/globals`
  (`@SerializedName`). Save all module `aO()` + `zb.zl()`; load disables all modules, applies each
  module JSON, then `zb.a(globals, modules)` (only theme/effects, gated by general setting).
  Tracks active config in `zb`.
- `go` (`ModuleStorage`) — `<data>/modules.json`, default auto-persist of all modules.
- `am` (`AccountStorage`) — `<data>/accounts.json`, array of `aj` (type MICROSOFT/CRACKED + data);
  `al` is the in-memory `AccountList`; `aj` is `Account`.
- `gh` (`FriendManager`) — `<data>/friends/friends.json`, `gg` = name + alias.
- `zl` (`TargetManager`) — `<data>/targets/targets.json`, `zk` = name.
  Both cache UUID→entry maps and clear on first tick after join.
- `vq` (`ScriptManager`) — `<data>/scripts/*.lua` + `loaded.json`; creates `wu` ScriptModules.
- `vn` (`RewoundChannel`) — handles `rewound:*` plugin channels (`rewound:hello`), registers
  payload types, implements the payload listener interface `b`.

## Event bus

- `di` = empty base `Event`; every event extends it.
- `dg` = `EventBusImpl extends com.moon.events.EventBus<T>`: caches `Class → Subscription[]` in a
  `ConcurrentHashMap`, invalidated on subscribe/unsubscribe; `publish` dispatches in priority order
  (`com.moon.events.priority.Priority`).
- `@Subscribe` handlers are registered/unregistered with module toggles.
- Mapped core events (semantic names, not confirmed by strings):
  `dq` module toggle `(state, module)`, `do` hidden `(new, old, module)`, `dr` suffix,
  `fa` key `(key, pressed)`, `fb` mouse `(button, pressed)`, `fe` packet `(outgoing, packet, cancel)`,
  `et` tick `PRE/POST` (+ re-entry counter), `gf` world render `PRE/POST` (published around hand
  rendering in `aua`; Lua hook `on_world_render`).

## Rejected / uncertain

- `acq`: tracks blocks/second (`Eq()`, displayed as `BPS` in HUD `os`) and a 1-second packet
  timestamp window (`Eo()`), but no canonical name found → left unmapped.
- `pt`/`ps`/`pu`: per-frame "update entity render bounding boxes" pass for ESP/StorageESP
  (`ps.sA()` on `gf` PRE; `pu` shrinks AABBs to visible frustum) → unmapped.
- `uf`/`up`: bitmap vs MSDF font registries → unmapped (fonts, out of scope).
- `zr`: mapped as `EnumSettingComponent`, but it is a GUI widget; another area may name it differently.
- `yy`: name follows `yn.MODULAR_LIST`; it is a mutable string list + selected value
  ("detection-strings"/"servers"), so `ModularListSetting` is a convention, not a string.
- `zb`: "GlobalSettings" (settings.json). Note the task brief called `am`/`zb` "config manager";
  in reality `am` = account storage and `dc` = named-config manager, `zb` = global settings.
- `ai`: `MoonMinecraft` is a descriptive name (subclass of `akz`/Minecraft with pre/post-init hooks);
  module `mt` already uses the display name "CustomMinecraft".
- `ph`: `MacOSRelauncher` (only `-XstartOnFirstThread` relaunch).
- No custom crash/exception handler: `ag.ae()` only wraps init in `try/catch (Throwable)` and logs to
  `client/init`; game crashes go through vanilla `bzm` (`"Exception in server tick loop"`).
- No standalone rotation manager or scheduler exists in the core: rotations live inside KillAura
  (`gt` + helpers `hh`/`hg`/`hf`); timing uses Minecraft's `cen` timer and the event bus; render
  task scheduling is the separate `engine/task` subsystem (`qg`/`sg`/`qi`).
- Duplicate names already present in `commands.json`/`modules.json` (`yl`, `yk`, `br`, `bs`, …) were
  kept identical for merge compatibility.
