# Moon Client 4.1.0 modules

Recovered 65 module classes from `src/ag.java`.

## Combat (9)

| Class | Display name | Obf | Description |
|---|---|---|---|
| `AntiBot` | Anti Bot | `gp` | Automatically detect and ignore bots |
| `AutoClicker` | Auto Clicker | `gq` | Automatically clicks for you |
| `Criticals` | Criticals | `gr` | Allows you to do critical hits on ground |
| `HitBox` | Hit Box | `gs` | Modifies the client hit-box expansion |
| `KillAura` | Kill Aura | `gt` | Attacks entities near you |
| `Reach` | Reach | `gu` | Modifies the client attacking reach |
| `Teams` | Teams | `gv` | Excludes team-mates from the KillAura |
| `Velocity` | Velocity | `gw` | Prevents you from receiving Knockback |
| `WTap` | WTap | `gx` | Automatically sprints and un-sprints to give your target more knock-back |

## Movement (12)

| Class | Display name | Obf | Description |
|---|---|---|---|
| `Jesus` | Jesus | `Jesus` | Vanilla: hovers with a non-zero Y delta to bypass NCP 3.15.x waterwalk; NCP 3.15.3: places real blocks, paced |
| `AntiVoid` | Anti Void | `iy` | Prevents you from falling into the void |
| `Flight` | Flight | `iz` | Lets you fly |
| `LongJump` | Long Jump | `ja` | Lets you jump further |
| `NoJumpDelay` | No Jump Delay | `jb` | Removes the jump delay when holding space |
| `NoSlowDown` | No Slowdown | `jc` | Disables slowdown from items and blocks |
| `SafeWalk` | Safe Walk | `jd` | Makes sure you don't fall off while walking |
| `Speed` | Speed | `je` | Make you walk faster |
| `Spider` | Spider | `jf` | Lets you climb walls |
| `Sprint` | Sprint | `jg` | Description |
| `Step` | Step | `jh` | Allows you to move up blocks faster |
| `TargetStrafe` | Target Strafe | `ji` | Strafes around the current kill aura target |

## Player (20)

| Class | Display name | Obf | Description |
|---|---|---|---|
| `AntiBlind` | Anti Blind | `kr` | Removes any blindness-effects |
| `AntiFireball` | Anti Fireball | `ks` | Automatically attacks nearby fireballs |
| `AntiResourceExploit` | Anti Resource Exploit | `kt` | Prevents the resource exploit fix from working |
| `AutoPlay` | Auto Play | `ku` | Automatically rejoins the gamemode you won/died in |
| `AutoRespawn` | Auto Respawn | `kv` | Respawns you automatically |
| `AutoTool` | Auto Tool | `kw` | Automatically switch tools for you |
| `BedBreaker` | Bed Breaker | `kx` | Breaks beds for you. Only for Watchdog and other bad anticheats right now! |
| `ChestStealer` | Chest Stealer | `ky` | Steals all important chest content for you |
| `FastPlace` | Fast Place | `kz` | Places blocks faster |
| `GuiMove` | Gui Move | `la` | Allows you to move in guis and inventories |
| `InventoryManager` | Inventory Manager | `lb` | Manages your inventory, keeping in clean and organized |
| `MiddleClickFriends` | Middle Click Friends | `lc` | Allows you to add friends by clicking the middle mouse button |
| `NoFall` | No Fall | `ld` | Reduces or prevents fall damage |
| `NoRotate` | No Rotate | `le` | Prevents rotation sets on setback |
| `Phase` | Phase | `lf` | Allows you to phase through blocks |
| `ScaffoldWalk` | Scaffold Walk | `lg` | Adapt Advanced scaffold: Stable/Hypixel rotations, tower/keep-Y and ground/air/speed motion; Speed overrides scaffold speed |
| `SessionInformation` | Session Information | `lh` | Displays information about your current session |
| `SpeedMine` | Speed Mine | `li` | Allows you to mine blocks faster |
| `ThePit` | The Pit | `lj` | Automatically use pit-items for you |
| `Timer` | Timer | `lk` | Speeds up your game |

## Visual (18)

| Class | Display name | Obf | Description |
|---|---|---|---|
| `Animations` | Animations | `mp` | Changes the minecraft item animation |
| `Camera` | Camera | `mq` | Applies multiple changes to your game visually and performance wise |
| `Capes` | Capes | `mr` | Allows you to have an own cape and one on other users |
| `ClickGUI` | Click Gui | `ms` | Displays an interface where you can change the modules settings |
| `CustomMinecraft` | Custom Minecraft | `mt` | Customizes the minecraft hud |
| `ESP` | ESP | `mu` | Draws an indicator to selected entity types |
| `FullBright` | Full Bright | `mv` | Adds a night vision effect to your player |
| `Glint` | Glint | `mw` | Allows you to customize the glint colors |
| `HUD` | HUD | `mx` | Draws a heads up display |
| `ModelModifier` | Model Modifier | `my` | Allows you to customize your player model and others |
| `Nametags` | Nametags | `mz` | Renders information about an entity over the entity |
| `Pointers` | Pointers | `na` | Draws out of fov pointers towards entities |
| `RenderProfiler` | Render Profiler | `nb` | Profiles the custom rendering pipeline on the CPU and GPU |
| `RichPresence` | Rich Presence | `nc` | Displays a rich presence in discord |
| `StorageEsp` | Storage ESP | `nd` | Displays storage blocks through walls |
| `TargetHud` | Target HUD | `ne` | Displays a target hud for killaura targets |
| `TimeChanger` | Time Changer | `nf` | Changes your local world time |
| `Trajectories` | Trajectories | `ng` | Draws a path to where your projectile will go at |

## Exploit (6)

| Class | Display name | Obf | Description |
|---|---|---|---|
| `Backtrack` | Backtrack | `ih` | Abuses minecraft networking to give you a reach advantage |
| `Blink` | Blink | `ii` | Abuses minecraft networking to give you a positioning advantage |
| `Disabler` | Disabler | `ij` | Used to disable parts of servers anti-cheats |
| `PacketSniffer` | Packet Sniffer | `ik` | Allow you to print out packets sent by the server |
| `PingSpoof` | Ping Spoof | `il` | Spoofs your ping by delaying packets |
| `Tickbase` | Tickbase | `im` | Abuses Timer balance checks to give you a reach advantage |
