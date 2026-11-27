# Commands, configs, friends/targets, scripting

Scope: `ag.java` command block, config/profile storage, friend/target stores, JLua bridge.
All obf names are from `src/`; nothing under `src/` was modified.

## 1. Command architecture

Registration (single block, `ag.java:171-194`):

```java
Map var38 = var1.am().cd();                       // bv -> map name->Command
var1.aj().subscribe(new co(var38));               // execution handler
var1.aj().subscribe(new cp(var38));               // tab-complete handler
var1.am().a(new cq("bind", "...", new String[]{"b"}));   // + 10 more
...
for (bt c : var38.values()) c.bT();               // reflect over bw fields
for (bt c : new ArrayList(var38.values()))
   for (String alias : c.bW()) var38.put(alias, c); // aliases into same map
```

| obf | Real | Evidence |
|---|---|---|
| `bt` | `Command` | abstract, ctor `(name, description, aliases)`, abstract `bS()` = execute, `bT()` scans own fields for `bw` args (`command` logger) |
| `bv` | `CommandManager` | only field `Map<String,bt>`; `a(bt)` puts `name().toLowerCase()`; `cd()` returns map |
| `co` | `CommandHandler` | `@Subscribe a(dm)`; if chat text starts with `"."` → cancel, split, fuzzy lookup, parse args, run `bS()`, else print usage (`Example Syntax: .name ...`) |
| `cp` | `CommandCompleter` | `@Subscribe a(dl)` (tab-complete event); `FuzzySearch` for command/argument suggestions |
| `bw` | `CommandArgument<T>` | `Q(String)` parse, `R(String)` suggest, `ce()` split mode, `cf()` variadic-ish, `ch()` optional |
| `bx` | `CommandArgumentBuilder` | `.U(name).V(desc).cj().ck()` fluent builder |
| `bu` | `CommandExecutionResult` | `toString` = `CommandExecutionResult.CommandExecutionResultBuilder(success=…, argument=…, info=…)` |
| `br` | `InputSource` | `KEYBOARD, MOUSE`; serialized as `inputSource` |
| `bs` | `PressType` | `@by(cl={"press","hold"}) enum {PRESS, HOLD}`; serialized as `pressType` |
| `by` | `ArgumentNames` | runtime annotation `String[] cl()` mapping enum constants to CLI words |
| `bz` | (arg split mode) | `ALWAYS, SPACE` – controls tab-complete token consumption; not mapped |

Argument types: `cm` `ModuleArgument` (`ah(name)` lookup), `cn` `StringArgument`, `ci` `EnumArgument` (uses `@by` words),
`cj` `FloatArgument` (clamped min/max), `ch` `ConfigArgument` (last resort fuzzy over `ConfigManager` names).
Both `cm` and `ci` return `bz.ALWAYS` (consume rest of line).

## 2. Commands (as registered in `ag`)

| obf | name | aliases | args | behaviour |
|---|---|---|---|---|
| `cq` | `bind` | `b` | module, key, action | sets key + `InputSource` + `PressType` on module; `MOUSE<n>` → button n, else `Keyboard.getKeyIndex` |
| `cz` | `toggle` | `t` | module | `module.dX()` (flip state) |
| `cr` | `config` | `c`, `conf` | action, name | LOAD/SAVE/DELETE/LIST/FOLDER through `dc` |
| `cs` | `friend` | `f` | action, name, alias | ADD/REMOVE/CLEAR/LIST through `gh` |
| `cy` | `target` | – | action, name | ADD/REMOVE/CLEAR/LIST through `zl` |
| `ct` | `hide` | – | module | `module.s(!module.ea())` (arraylist visibility) |
| `da` | `vclip` | – | distance (-10..10) | `thePlayer.setPosition(x, y+d, z)` |
| `cu` | `hclip` | – | distance (0..10) | moves along yaw (`-sin(yaw)*d`, `cos(yaw)*d`) |
| `cx` | `script` | `s` | action, name | LOAD/UNLOAD/RELOAD/DELETE/LIST/FOLDER through `vq` |
| `cv` | `ign` | – | – | copies `thePlayer.getName()` to clipboard |
| `cw` | `profiler` | `prof` | action | DUMP (writes profile via `po.a`), RESET (`pr.si()`); requires `pr.pG()` |

Enums are annotated `@by(cl={...})`, e.g. `cr.a {load,save,delete,list,folder}`.

## 3. Config / profile storage

The data root is `new File("Moon 4.0")` (`ag.java:26`), stored as `ah.au()`.

| obf | Real | File / role |
|---|---|---|
| `dc` | `ConfigManager` | `<root>/configs/*.json`, map name→`db`; `X`=save, `Y`=load, `Z`=delete, `cz`=rescan, `ac`=name regex `[A-Za-z0-9 _\-]{1,32}` |
| `db` | `Config` | one file: `{name, modules:[module objects], globals:{…}}` (Gson `@SerializedName`) |
| `zb` | `GlobalSettings` | `<root>/settings.json` = `{sections:{theme,effects,general,inventory}, active-config}`; `zl()` returns appearance-only globals (theme+effects); `cB()/bJ()` active config name |
| `go` | `ModuleStorage` | `<root>/modules.json` – flat array of module objects, "user configurations" |
| `am` | `AccountStorage` | `<root>/accounts.json` – array of `aj`, "saved alts" (not configs; `am` is *accounts*, not profiles) |
| `al` | `AccountList` | in-memory `List<aj>` (`ah.ax()`) |
| `aj` | `Account` | `{type, data}`; `aN()` starts auth via `as.authenticator()` |
| `zd` | `SettingsMigrator` | migrates old `clickgui.color`/`effects.*` module settings into sections |

Save/load order (`ah.ah()`, called on shutdown): accounts → `modules.json` → friends → targets → scripts (`loaded.json`) → `settings.json`.
Config load (`db.d`): disables every module, then applies each stored module json to live module (`gj.a(json,false)`), then `GlobalSettings.a(globals, modules)` (applies theme/effects only if `general.apply-config-theme` is on).

Section classes `zj theme`, `zf effects`, `zg general`, `zh inventory` (ids/fancy names from their `super(...)` calls); base `zi` holds `defaults` + heading map.

## 4. Friends / targets

| obf | Real | Notes |
|---|---|---|
| `gh` | `FriendManager` | `<root>/friends/friends.json`; `f(name, alias)` add, `remove`, `c(Entity)`/`b(Entity)` cached lookup, clears cache on respawn (`et` POST, `ticksExisted<=1`) |
| `gg` | `Friend` | Gson `{name, alias}` |
| `gi` | `FriendStore` | wrapper `{friends:[…]}`; `toString` literally `FriendStore(friends=…)` |
| `zl` | `TargetManager` | `<root>/targets/targets.json`; `bM(name)` add, `remove`, `i(Entity)`/`h(Entity)` lookup, same respawn cache reset |
| `zk` | `Target` | Gson `{name}` |
| `zm` | `TargetStore` | wrapper `{targets:[…]}`; `toString` `TargetStore(targets=…)` |

`nu` is **not** friend/target related: ctor `nu(mu ESP, nd StorageEsp)`, starts daemon thread `"Moon Entity Ticking"`, batches ESP/StorageESP layers and replays them on world render. Likely an ESP render scheduler; name left unmapped.

## 5. Lua scripting bridge (JLua / luaj)

| obf | Real | Evidence |
|---|---|---|
| `vq` | `ScriptManager` | `<root>/scripts/*.lua`; `loaded.json` (`vs`) re-enables previously loaded scripts; `e`/`f`/`g` load/unload/reload, `aY` delete, `aZ`/`ba` lookup, `yi` save |
| `vp` | `ScriptEngine` | builds `Globals`, installs `LoadState`/`LuaC`, loads script source, then collects new `wu` modules created during execution |
| `vo` | `Script` | `{name, source, enabled, error, List<gj> modules}` |
| `vs` | `ScriptStore` | `{scripts:[vr]}` |
| `vr` | `ScriptEntry` | `{name, scriptPath}` |
| `wu` | `ScriptModule` | `extends gj(..., gk.SCRIPTS)`; dispatches Lua callbacks |
| `wb` | `LuaLibrary` | abstract `tableName()` + `compose(LuaTable)` |

Sandbox (`vp.a(Globals)`): loads Base/Package/Bit32/Table/String/Coroutine/Math/Io/Os/Luajava, then nils
`collectgarbage, dofile, loadfile, module, require, package, io, os, print, luajava, debug, newproxy, __inext`.

Exposed Lua tables → library class → API impl:

| Lua table | obf | impl class |
|---|---|---|
| `client` | `vu` `ClientLibrary` | `we` (`ClientFunctions`) |
| `modules` | `vy` `ModulesLibrary` | `wi` (`ModulesFunctions`) |
| `world` | `wc` `WorldLibrary` | `wl` (`WorldFunctions`) |
| `player` | `vz` `PlayerLibrary` | `wj` (`PlayerFunctions`) |
| `inventory` | `vx` `InventoryLibrary` | `wh` (`InventoryFunctions`) |
| `font` | `vv` `FontLibrary` | `wf` (`FontFunctions`) |
| `render.immediate` | `vw` | `wg` (`ImmediateRenderFunctions`) |
| `render.batched` | `vt` | `wd` (`BatchedRenderFunctions`) |
| `render.state` | `wa` | `wk` (`StatesRenderFunctions`) |
| `enums` / `types` | `vp.xV()/xW()` | coerced `com.moon.scripting.api.enums/types` |

`wm` `LuaTypeTranslator` maps API types → Lua tables (`Block, Potion, RayCastResult, Item, Enchantment, xy/RenderBatch`).
`ww` `PacketTranslatorRegistry` + `wv` `PacketTranslator` convert packets for `on_packet_send` / `on_packet_receive`.

`ScriptModule` callbacks: `on_enable`, `on_disable`, `on_tick`, `on_update` (pos/yaw/pitch/ground, write-back),
`on_move`, `on_packet_send`, `on_packet_receive`, `on_overlay_render`, `on_world_render`, `on_effect_render`.
Module registration API (`wi.register`) creates the `wu`, adds an `individual-module-color` setting and registers it
with `ModuleManager`/`bo`; also `create_{boolean,integer,float,color,text}_setting`, `set_setting`, `get_setting`,
`set_state`, `toggle`, `is_enabled`.

## 6. Settings serialization

`yl` `SettingsContainer` reflects declared fields of type `yk` into a list (`settings/container` logger).
`yk` `Setting<T>`: `yt()` → JsonObject, `b(JsonObject)` ← load, `yn yu()` type, visibility/supplier support.
`yn` `SettingType`: `BOOLEAN, COLOR, ENUM, FLOAT, INTEGER, GROUP, MULTIPLE_CHOICE, MODE, STRING, BUTTON, MODULAR_LIST, BEZIER, INVENTORY_LAYOUT`.

| obf | Real | `yn` |
|---|---|---|
| `yp` | `BooleanSetting` | BOOLEAN |
| `yt` | `FloatSetting` | FLOAT |
| `yv` | `IntegerSetting` | INTEGER |
| `yr` | `ColorSetting` | COLOR (ARGB int) |
| `za` | `StringSetting` | STRING |
| `ys` | `EnumSetting` | ENUM |
| `yx` | `ModeSetting` | MODE |
| `yz` | `MultiSelectSetting` | MULTIPLE_CHOICE |
| `yy` | `ModularListSetting` | MODULAR_LIST |
| `yw` | `InventoryLayoutSetting` | INVENTORY_LAYOUT |
| `yo` | `BezierSetting` | BEZIER |
| `yq` | `ButtonSetting` | BUTTON |
| `yu` | `SettingGroup` | GROUP |

Confirmed by `wi.set_setting`/`create_*_setting` instantiating exactly these classes.

Module JSON (`gj.aO()`): `{name, state, hidden, key, inputSource, pressType, settings:[{name, value|…}]}`.
`gj.a(JsonObject, boolean applyKeybind)` restores state, keybind (only when flag true), hidden, then each setting by name.

## 7. Notes / open items

- `am` is account storage, not a config/profile manager (log strings "account storage", "saved alts"); configs live in `dc`/`db`.
- Unmapped on purpose: `bz` (arg split mode), Lua `*Functions` impls (`we wi wl wj wh wf wg wd wk`), event types `dm`/`dl`, `nu`.
- `ah.an()` (`bo`) is a simple ordered module list used by script registration, not the module manager.
