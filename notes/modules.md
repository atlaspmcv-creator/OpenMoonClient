# Module system — Moon Client 4.1.0

All names below are in the default package. Evidence comes from the decompiled
`src/ag.java` (registration) and the module/framework sources.

## Framework

| Obf | Name | Evidence |
|---|---|---|
| `gj` | `Module` | `public class gj extends yl implements bq`; ctor `(String name, String fancyName, String description, gk category)`; holds key/input source/hidden; `r(boolean)` toggles + (un)subscribes to the `EventBus`; `aO()`/`a(JsonObject,..)` persist state and settings. |
| `gm` | `ModuleManager` | Wraps `gn`; `a(gj)` add, `b(gj)` remove, `ah(String)` by lowercase name, `f(Class)` by type, `a(gk)` list by category, `ee()` registry. Obtained in `ag` via `ah.aJ().ak()`. |
| `gk` | `ModuleCategory` | `enum gk implements ym` with `COMBAT("Combat")`, `MOVEMENT`, `PLAYER`, `EXPLOIT`, `VISUAL`, `SCRIPTS("Scripts")`, each with an icon code. |
| `gn` | `ModuleRegistry` | Holds `Map<String, gj>` keyed by `name().toLowerCase()` plus a `MutableClassToInstanceMap<gj>`; `wu` instances are excluded from the class map. |
| `gl` | `ModuleReference` | Lazy module holder: `module()` resolves `ah.aJ().ak().f(el)` on first use; returned by `yj.mode()`. |
| `yl` | `SettingContainer` | Base of `gj` and `zi`; collects all `yk` fields reflectively into `List<yk> settings` (`yA()`), lookup by id (`bg`). |
| `yk` | `Setting` | `public abstract class yk<T>`; `bG()` = setting id, `displayName()`, JSON (de)serialization. |
| `wu` | `ScriptModule` | `extends gj`; ctor `super(name, display, desc, gk.SCRIPTS)`; dispatches Lua callbacks `on_enable`, `on_disable`, `on_tick`, `on_update`, `on_move`, `on_packet_*`, `on_*_render`. |

Registration: `ag.ae()` line 42 `gm var10 = var1.ak();`, then lines 43–109 call
`var10.a(new XX("Name", "Display", "Description", gk.CATEGORY))` exactly 64 times.
Every registered class was confirmed as `public class XX extends gj` and present in
`client.jar` as `XX.class` (0 missing).

Category split: COMBAT 9, MOVEMENT 11, PLAYER 20, VISUAL 18, EXPLOIT 6 (= 64).

## Modules

`#Set` = number of fields of setting types (`yp/yt/yv/yr/ys/yx/yu/yq/yy/za/yo/yz/yw`),
including group containers; it is a rough size indicator, not a full settings dump.

| Obf | Class | Display | Cat | #Set | Description |
|---|---|---|---|---|---|
| `jg` | Sprint | Sprint | MOVEMENT | 2 | Description |
| `mx` | HUD | HUD | VISUAL | 62 | Draws a heads up display |
| `ms` | ClickGUI | Click Gui | VISUAL | 7 | Displays an interface where you can change the modules settings |
| `mq` | Camera | Camera | VISUAL | 22 | Applies multiple changes to your game visually and performance wise |
| `mu` | ESP | ESP | VISUAL | 69 | Draws an indicator to selected entity types |
| `gt` | KillAura | Kill Aura | COMBAT | 35 | Attacks entities near you |
| `ih` | Backtrack | Backtrack | EXPLOIT | 8 | Abuses minecraft networking to give you a reach advantage |
| `ii` | Blink | Blink | EXPLOIT | 6 | Abuses minecraft networking to give you a positioning advantage |
| `im` | Tickbase | Tickbase | EXPLOIT | 3 | Abuses Timer balance checks to give you a reach advantage |
| `lb` | InventoryManager | Inventory Manager | PLAYER | 10 | Manages your inventory, keeping in clean and organized |
| `ky` | ChestStealer | Chest Stealer | PLAYER | 10 | Steals all important chest content for you |
| `iz` | Flight | Flight | MOVEMENT | 16 | Lets you fly |
| `je` | Speed | Speed | MOVEMENT | 14 | Make you walk faster |
| `gw` | Velocity | Velocity | COMBAT | 11 | Prevents you from receiving Knockback |
| `ij` | Disabler | Disabler | EXPLOIT | 5 | Used to disable parts of servers anti-cheats |
| `lg` | ScaffoldWalk | Scaffold Walk | PLAYER | 41 | Automatically places blocks below you |
| `le` | NoRotate | No Rotate | PLAYER | 0 | Prevents rotation sets on setback |
| `il` | PingSpoof | Ping Spoof | EXPLOIT | 2 | Spoofs your ping by delaying packets |
| `ik` | PacketSniffer | Packet Sniffer | EXPLOIT | 2 | Allow you to print out packets sent by the server |
| `mt` | CustomMinecraft | Custom Minecraft | VISUAL | 4 | Customizes the minecraft hud |
| `jc` | NoSlowDown | No Slowdown | MOVEMENT | 3 | Disables slowdown from items and blocks |
| `la` | GuiMove | Gui Move | PLAYER | 3 | Allows you to move in guis and inventories |
| `ld` | NoFall | No Fall | PLAYER | 1 | Reduces or prevents fall damage |
| `lc` | MiddleClickFriends | Middle Click Friends | PLAYER | 0 | Allows you to add friends by clicking the middle mouse button |
| `kz` | FastPlace | Fast Place | PLAYER | 1 | Places blocks faster |
| `gq` | AutoClicker | Auto Clicker | COMBAT | 6 | Automatically clicks for you |
| `lj` | ThePit | The Pit | PLAYER | 3 | Automatically use pit-items for you |
| `mp` | Animations | Animations | VISUAL | 7 | Changes the minecraft item animation |
| `nf` | TimeChanger | Time Changer | VISUAL | 1 | Changes your local world time |
| `kw` | AutoTool | Auto Tool | PLAYER | 1 | Automatically switch tools for you |
| `gp` | AntiBot | Anti Bot | COMBAT | 2 | Automatically detect and ignore bots |
| `nc` | RichPresence | Rich Presence | VISUAL | 0 | Displays a rich presence in discord |
| `ne` | TargetHud | Target HUD | VISUAL | 6 | Displays a target hud for killaura targets |
| `nb` | RenderProfiler | Render Profiler | VISUAL | 6 | Profiles the custom rendering pipeline on the CPU and GPU |
| `gu` | Reach | Reach | COMBAT | 3 | Modifies the client attacking reach |
| `gs` | HitBox | Hit Box | COMBAT | 2 | Modifies the client hit-box expansion |
| `lk` | Timer | Timer | PLAYER | 7 | Speeds up your game |
| `ji` | TargetStrafe | Target Strafe | MOVEMENT | 4 | Strafes around the current kill aura target |
| `iy` | AntiVoid | Anti Void | MOVEMENT | 2 | Prevents you from falling into the void |
| `na` | Pointers | Pointers | VISUAL | 13 | Draws out of fov pointers towards entities |
| `ja` | LongJump | Long Jump | MOVEMENT | 3 | Lets you jump further |
| `jf` | Spider | Spider | MOVEMENT | 1 | Lets you climb walls |
| `gr` | Criticals | Criticals | COMBAT | 2 | Allows you to do critical hits on ground |
| `kt` | AntiResourceExploit | Anti Resource Exploit | PLAYER | 0 | Prevents the resource exploit fix from working |
| `lh` | SessionInformation | Session Information | PLAYER | 11 | Displays information about your current session |
| `gx` | WTap | WTap | COMBAT | 6 | Automatically sprints and un-sprints to give your target more knock-back |
| `mv` | FullBright | Full Bright | VISUAL | 0 | Adds a night vision effect to your player |
| `gv` | Teams | Teams | COMBAT | 3 | Excludes team-mates from the KillAura |
| `mr` | Capes | Capes | VISUAL | 0 | Allows you to have an own cape and one on other users |
| `jb` | NoJumpDelay | No Jump Delay | MOVEMENT | 0 | Removes the jump delay when holding space |
| `jd` | SafeWalk | Safe Walk | MOVEMENT | 2 | Makes sure you don't fall off while walking |
| `kv` | AutoRespawn | Auto Respawn | PLAYER | 0 | Respawns you automatically |
| `kr` | AntiBlind | Anti Blind | PLAYER | 0 | Removes any blindness-effects |
| `ku` | AutoPlay | Auto Play | PLAYER | 0 | Automatically rejoins the gamemode you won/died in |
| `mz` | Nametags | Nametags | VISUAL | 7 | Renders information about an entity over the entity |
| `mw` | Glint | Glint | VISUAL | 1 | Allows you to customize the glint colors |
| `my` | ModelModifier | Model Modifier | VISUAL | 2 | Allows you to customize your player model and others |
| `ng` | Trajectories | Trajectories | VISUAL | 1 | Draws a path to where your projectile will go at |
| `li` | SpeedMine | Speed Mine | PLAYER | 3 | Allows you to mine blocks faster |
| `ks` | AntiFireball | Anti Fireball | PLAYER | 2 | Automatically attacks nearby fireballs |
| `nd` | StorageEsp | Storage ESP | VISUAL | 24 | Displays storage blocks through walls |
| `jh` | Step | Step | MOVEMENT | 3 | Allows you to move up blocks faster |
| `kx` | BedBreaker | Bed Breaker | PLAYER | 9 | Breaks beds for you. Only for Watchdog and other bad anticheats right now! |
| `lf` | Phase | Phase | PLAYER | 1 | Allows you to phase through blocks |

## Setting types (role only, not mapped in JSON)

`yo` float/bezier curve, `yp` boolean, `yq` button, `yr` colour (int), `ys` enum value,
`yt` float slider, `yu` group, `yv` int slider, `yw` keybind array, `yx` mode (enum +
`yj`), `yy` string, `yz` enum multi-select map, `za` text field.

Obvious top-level settings (examples): KillAura — Aiming/Attack Reach, CPS, Rotate,
Rotation Speed, Auto block; HUD — Scale, Module List, Watermark, Information, Potions;
ESP — 2D Box, 2D Health, Glow, Outline, 3D Box; ScaffoldWalk — Edge box size, Search
radius, Tower, Sneak/Placement/Rotation groups; Velocity — Horizontal/Vertical
modifier, Modify explosions; Flight — Vertical/Horizontal Speed, Verus and Watchdog
branches; Speed — NCP/Watchdog/Strafe/Universo/Vanilla branches.

## Inner classes

`client.jar` contains 65 `XX$a..` inner classes. All are declared in their outer
`.java` file (Vineflower merges them) and were mapped mechanically (`gt` ->
`KillAura`, so `gt$a` -> `KillAura$a`). Most are mode enums implementing `ym`
and/or `yj`; `ih$b` and `lj$a` are private helper classes.

Counts: mx 9, mu 6, gt 7, lg 6, lb 3; ih, ii, je, ik, jc, gp, gx have 2 each; then
ms, im, iz, gw, ij, ld, il, lj, mp, ne, lk, iy, na, ja, jf, gr, mz, my, jh, lf have
1 each (= 65). Modules without real inner classes: jg, mq, ky, le, mt, la, lc, kz,
nf, kw, nc, nb, gu, gs, ji, kt, lh, mv, gv, mr, jb, jd, kv, kr, ku, mw, ng, li, ks,
nd, kx; `gq` only has the synthetic `gq$1` switch holder.

## Uncertain / intentionally omitted

- `gn`, `gl`, `yl`, `yk` real names are unrecoverable; the labels above describe
  proven roles (`ModuleRegistry`, `ModuleReference`, `SettingContainer`, `Setting`).
- `ym` is a one-method display-name interface (`displayName()`) implemented by `gk`
  and the mode enums; `yj` is a `mode()` provider returning `gl<T>`. Both are
  framework-adjacent but not mapped to avoid guessing names.
- `jc$1` and `gq$1` are compiler-generated enum switch-map holders
  (`static final int[]`), not real nested classes; excluded.
- Inner simple names are arbitrary letters from the obfuscator; the mappings preserve
  them rather than inventing semantic names.
