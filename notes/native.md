# Moon Client 4.1.0 — network, auth and native findings

Scope: `net.minecraft.network*`, Netty pipeline, `rewound:*` channels, Microsoft/account auth, and the bundled `moon-api` natives. Source references are to `moon-deobf/src` unless noted. Output map: `maps/network.json` (171 entries).

## 1. Native libraries

Extracted temporarily from `client.jar` (archive paths `natives/moon-api-win64.dll` / `natives/moon-api-linux.so`); hashes are of the extracted members:

| File | Size | SHA-256 |
|---|---:|---|
| `natives/moon-api-win64.dll` | 6,065,664 | `B7F282B778ECF9C36C43489925CD41764C47BC47C42C696408582AE8ACDDE318` |
| `natives/moon-api-linux.so` | 4,110,531 | `740731A8439087A54B3D983CFFCF6AF1113DF4B3561C85AF6E6B1EE24EA44CF1` |

### Exports (both platforms, x86-64)

```
Java_com_moon_security_API_getHWID
Java_com_moon_security_API_getHost
Java_com_moon_security_API_getSparkyDisabler
Java_com_moon_security_API_initialize
```

Windows also contains the literal `api_native.dll`. The exports mean the intended Java class is `com.moon.security.API` with `native` methods `getHWID`, `getHost`, `getSparkyDisabler`, `initialize`.

### PE imports (full import table)

| DLL | Functions |
|---|---|
| `ADVAPI32.dll` | `RegOpenKeyExW` |
| `KERNEL32.dll` | `IsProcessorFeaturePresent`, `GetVersion`, `GetModuleFileNameW`, `LocalAlloc`, `LocalFree`, `ExitProcess`, `LoadLibraryA`, `GetModuleHandleA`, `GetProcAddress` |
| `USER32.dll` | `CharUpperBuffW` |
| `ole32.dll` | `CoTaskMemAlloc` |
| `VCRUNTIME140.dll` / UCRT | `__std_type_info_destroy_list`, `strlen`, `_cexit`, `free` |

### ELF (Linux) dependencies / symbols

`NEEDED`: `libgcc_s.so.1`, `libc.so.6`, `ld-linux-x86-64.so.2`, `libdl.so.2`, `libstdc++.so.6`.
Visible libc imports: `getenv`, `gethostname`, `gnu_get_libc_version`. Exported JNI symbols are at `0x6e80`–`0x7820` (`.dynsym`).

### Interpretation

- No networking APIs are imported on either platform (no `ws2_32`, `winhttp`, `urlmon`, `curl`, OpenSSL, `socket`). The library is not an HTTP/auth client.
- No OS crypto API is imported (`bcrypt`/`crypt32` absent). Registry reads plus process/module paths, `CharUpperBuffW` normalization, `IsProcessorFeaturePresent`, `GetVersion`, `gethostname`/`getenv` match a **hardware/OS fingerprint** helper (`getHWID`, `getHost`).
- `LoadLibraryA` + `GetProcAddress` + literal `api_native.dll` suggest optional dynamic dispatch to a companion DLL. No `api_native.dll` is shipped in the install.
- `getSparkyDisabler` is a boolean/gate function; “Sparky” is not referenced anywhere in the Java strings, so its target cannot be identified from this jar.
- No plaintext URLs, hostnames, API keys or JWT strings were recovered. The body of the library appears to keep sensitive strings encrypted/packed; only JNI names and imports are readable.
- **Java-side loader is absent from this build.** `com/moon/security` does not exist in `client.jar` (3,920 class entries), and no bundled library jar contains it. There is no `System.loadLibrary`, `Native.load("moon-api")` or `com.moon.security.API` reference in `src/`. The only JNA use is `acd` (`shell32` / `libgio`) for opening URLs. Runtime log `moon/logs/game-1795710327.log` shows that JNA call failing but no native security API load.
- Conclusion: the DLL/SO is a launcher/injected **HWID + host + Sparky-gate** helper. It is unused by the shipped client code path analysed here.

## 2. Authentication and accounts

### Microsoft / Xbox Live flow (`ax`, `ay`)

`ax` is a self-contained Microsoft auth client (`java.net.http` + HtmlUnit), not authlib. Constants and endpoints:

- OAuth client ID `54fd49e4-2103-4044-9603-2b028c814ec3`, redirect `http://localhost:42000`
- Xbox client IDs `000000004420578E`, `000000004C12AE6F`; relying party `service::user.auth.xboxlive.com::MBI_SSL`
- `https://login.live.com/oauth20_authorize.srf`
- `https://login.live.com/oauth20_token.srf`
- `https://login.live.com/oauth20_desktop.srf`
- `https://user.auth.xboxlive.com/user/authenticate`
- `https://xsts.auth.xboxlive.com/xsts/authorize`
- `https://api.minecraftservices.com/authentication/login_with_xbox`
- `https://api.minecraftservices.com/entitlements/mcstore`
- `https://api.minecraftservices.com/minecraft/profile`
- `https://api.minecraftservices.com/minecraft/profile/name/{name}/available`
- `https://api.mojang.com/users/profiles/minecraft/{name}` (`au`)

`ax` method chain: OAuth code/refresh token → Xbox user token → XSTS token → Minecraft access token → profile (UUID/name), plus entitlement and name-availability/name-change calls. `ay` runs a `com.sun.net.httpserver.HttpServer` on `localhost:42000`, handles the OAuth redirect, builds `cei` and calls `akz.a(Session)` (`ay.java`). Logs: “Trying to log in to account received through gateway” / “Successfully logged in to account …”.

Cookie login (`ax.a(az)`, `ax.b(az)`): parses a Netscape `cookies.txt` (7 tab-separated fields) in `ba` (tag `cookies/parser`), serializes a `Cookie:` header in `az`, then drives `login.live.com` with HtmlUnit and clicks `idBtn_Accept` (`ax.java:74-115`). `ba`/`az` are therefore cookie-file auth helpers.

### Session, proxies, account store

- `cei` = Minecraft `Session` (`username`, `playerID`, `token`, `legacy`/`mojang` type); `aBC()` returns `token:<token>:<uuid>`.
- `apr` = `GameConfiguration`, `aps` = `Main`; `aps` parses proxy host/port/user/pass and creates a `SOCKS` proxy (`aps.java:53-63`). `akz` passes it to `YggdrasilAuthenticationService` and stores `MinecraftSessionService` (`akz.java:164-165`).
- Account model (Moon): `aj` = account entry (`type` + `data` JSON), `as` = `AccountType` (`MICROSOFT`/`CRACKED`), `an` = authenticator interface, `ao` = cracked authenticator, `ap` = Microsoft authenticator, `am` = `accounts.json` store; `aq`/`at`/`ar` are the account-data base / Microsoft token data / per-server session stats. Only the high-confidence account classes (`aj`, `am`, `an`, `ao`, `ap`, `as`, `ax`, `ba`) are in the JSON; `aq`/`at`/`ar`/`ay`/`az` are described here but left unmapped because their exact original names are inferred from fields only.
- `bbr` = `SkinManager` (uses `MinecraftSessionService.getTextures`), `bzm` = `MinecraftServer` (also owns `NetworkSystem`/session service).

### TheAltening

`api-4.1.0.jar` is the TheAltening API (`com/thealtening/api/...`), and `auth-3.0.2.jar` is TheAltening auth (`com/thealtening/auth/...`). Both are present in `installs/4.1.0-.../libraries`, but:

- `client.jar` contains no `thealtening` / `Altening` / `ServiceSwitcher` string or class reference.
- No source class imports or mentions `com.thealtening`.
- `patched-authlib.jar` is also shipped.

So TheAltening is a shipped but unreferenced launcher dependency in this build; account auth is the native Microsoft flow above (plus cracked/cookie accounts).

## 3. Network stack

### Core mappings (evidence in parentheses)

| Obf | Real | Evidence |
|---|---|---|
| `bts` | `net/minecraft/network/NetworkManager` | extends `SimpleChannelInboundHandler<Packet>`, owns `Channel`, pipeline, encryption/compression toggles (`bts.java`) |
| `btt` | `net/minecraft/network/NetworkSystem` | server `ServerBootstrap`, endpoint list, owns `MinecraftServer` (`btt.java`) |
| `btj` | `net/minecraft/network/EnumConnectionState` | enum `HANDSHAKING/PLAY/STATUS/LOGIN`, `registerPacket(direction, class)`, packet-id BiMap |
| `btk` | `net/minecraft/network/EnumPacketDirection` | enum `SERVERBOUND, CLIENTBOUND` |
| `btl` | `net/minecraft/network/INetHandler` | only `disconnect(IChatComponent)` |
| `btu` | `net/minecraft/network/Packet` | `readPacketData`/`writePacketData`/`processPacket` |
| `btv` | `net/minecraft/network/PacketBuffer` | extends Netty `ByteBuf`, VarInt/String/UUID helpers |
| `btm` | `net/minecraft/network/NetHandlerPlayServer` | server play handler, `playerEntity`, keep-alive/ping, implements `INetHandlerPlayServer` |
| `btx` | `net/minecraft/server/network/LegacyPingHandler` | 0xFE legacy ping on server bootstrap |
| `btn`/`bto` | `NettyCompressionDecoder`/`Encoder` | `Inflater`/`Deflater`, threshold |
| `btp`/`btq`/`btr` | `NettyEncryptingDecoder`/`Encoder`/`NettyEncryptionTranslator` | `Cipher`, reusable byte buffers |
| `cdq`/`cds` | `net/minecraft/util/MessageDeserializer2`/`MessageSerializer2` | Forge framing codecs (vanilla `NettyVarint21FrameDecoder`/`Encoder` slots): 3-byte VarInt length framing |
| `cdp`/`cdr` | `net/minecraft/util/MessageDeserializer`/`MessageSerializer` | packet-id lookup through `EnumConnectionState`, `PACKET_RECEIVED`/`PACKET_SENT` markers |
| `buc`/`bud`/`buk`/`bul` | `INetHandlerLoginClient`/`LoginServer`/`PlayClient`/`PlayServer` | method signatures are the 1.8.9 handler interfaces |
| `asd` | `net/minecraft/client/network/NetHandlerLoginClient` | handles `S01EncryptionRequest`/`S02LoginSuccess`, joins session, installs `ase` |
| `cai` | `net/minecraft/server/network/NetHandlerLoginServer` | server login state machine, verify token, session service |
| `ase` | `net/minecraft/client/network/NetHandlerPlayClient` | ~70 `onPacket` handlers, `playerInfoMap`, `netManager`, world/client |
| `asf` | `net/minecraft/client/network/NetworkPlayerInfo` | GameProfile, gamemode, latency, skin/cape |
| `asg` | `net/minecraft/client/network/OldServerPinger` | `pingDestinations`, status ping + 0xFE compatibility fallback (`asg.java:33-135`) |
| `arx`/`arw`/`aru`/`arv` | `ServerData`/`ServerAddress`/`GuiConnecting`/`PlayerControllerMP` | server list entry, host:port + SRV parse, connector thread, client player controller |
| `alt`/`alv` | `AbstractClientPlayer`/`EntityPlayerSP` | skin/cape/playerInfo; `sendQueue` = `NetHandlerPlayClient`, movement input |
| `asa` | `net/minecraft/client/multiplayer/WorldClient` | extends `World`, holds `NetHandlerPlayClient` |
| `asb` | `net/minecraft/client/network/LanServerDetector` | multicast LAN discovery, `LanServerInfo` inner |
| `bnh` | `net/minecraft/entity/player/EntityPlayerMP` | `playerNetServerHandler`, `MinecraftServer`, item-in-world manager |
| `bzm` | `net/minecraft/server/MinecraftServer` | proxy/auth services, `NetworkSystem`, player list |
| `bbr` | `net/minecraft/client/resources/SkinManager` | texture cache + `MinecraftSessionService` |
| `ccj` | `net/minecraft/util/CryptManager` | AES/RSA key generation, server-id hash, cipher factory |
| `cei` | `net/minecraft/util/Session` | `token:<token>:<uuid>`, legacy/mojang |
| `aiz` | `net/minecraft/block/BlockSlime` | slime block material/tab, 0.4 motion multiplier (not network; requested name checked) |

### Netty pipeline (`bts.java:97-103`)

```
timeout(30s) -> splitter (cdq = MessageDeserializer2) -> decoder (cdp, CLIENTBOUND)
             -> prepender (cds = MessageSerializer2) -> encoder (cdr, SERVERBOUND)
             -> packet_handler (NetworkManager)
```

Encryption is inserted before `splitter`/`prepender` (`btp`/`btq`), compression before `decoder`/`encoder` (`btn`/`bto`). When ViaVersion’s protocol differs, `pv` + `ProtocolPipelineImpl` and `pz` handlers are inserted into the same pipeline (`bts.java:104-120`); `adq`/`adz` are the Moon ViaVersion platform.

Handshake/login: `aru` opens `bts`, sends `C00Handshake` (`bub`) then `C00PacketLoginStart` (`bue`); `asd` handles encryption and switches to `ase`. Server side is `btt` + `cai` + `btm`.

## 4. Custom Moon/Hypixel “rewound” channel

`a` is the Rewound packet registry singleton; channels are `rewound:*` (`a.java:29-43`). `vn` implements the Rewound mod interface, receives `S3F PacketCustomPayload` (`bxr`), ignores non-`rewound:` channels, registers the channel list through `REGISTER`/`C17PacketCustomPayload` (`bvg`), and dispatches into the registry (`vn.java:11-95`).

| Channel | Clientbound | Serverbound |
|---|---|---|
| `rewound:hello` | `o` ClientboundHelloPacket | — |
| `rewound:ping` | `q` ClientboundPingPacket | `aa` (unmapped) |
| `rewound:party_info` | `p` ClientboundPartyInfoPacket | `z` (unmapped) |
| `rewound:player_info` | `r` ClientboundPlayerInfoPacket | `ab` (unmapped) |
| `rewound:register` | — | `ac` ServerboundRegisterPacket (name inferred) |
| `rewound:location` | `x` ClientboundLocationPacket | — |
| `rewound:game_start` | `w` ClientboundGameStartPacket | — |
| `rewound:game_finish` | `u` ClientboundGameFinishPacket | — |
| `rewound:game_rejoin` | `v` ClientboundGameRejoinPacket | — |
| `rewound:pit_events` | `y` ClientboundPitEventsPacket | — |

Packet names for `o`, `p`, `q`, `r`, `t`, `u`, `x`, `y` are taken directly from their `toString()` output (`Clientbound*Packet{...}`). `v`/`w` are inferred from their channel registration (`game_rejoin`/`game_start`) and shared `t` base. `ac` is inferred from `rewound:register` and its `wantedPackets` map. `z`/`aa`/`ab` are left unmapped because they have no name-bearing strings.

## 5. Packet map generation

`maps/network.json` contains all 110 vanilla 1.8.9 packet classes plus the core classes above. The mapping was produced mechanically and then spot-checked:

1. Parse `btj.java` registration order per state and direction. Counts: PLAY = 74 clientbound / 26 serverbound; STATUS = 2/2; LOGIN = 4/2; HANDSHAKING = 0/1.
2. Pair those sequences with `net.minecraft.network.EnumConnectionState$1..$4` registration order from the MCP 1.8.9 mapped jar (JDK 27 `javap`).
3. Verify protocol ids/fields on samples: `bxk` index 0x38 (player list item), `bxr` 0x3F (custom payload), `bxj` 0x37 (statistics), `bvg` 0x17 (custom payload), `q`/`p`/`r` all expected fields.
4. Verify inner-class order by constructors: `bwd$a/b/c` = S15 RelMove / S16 Look / S17 LookMove; `bup$a/b/c` = C04 Position / C05 Look / C06 PosLook.

This gives high confidence for every vanilla packet entry, including nested classes (`bup$a`, `bwd$a`, ...).

## 6. Deliberately not mapped / low confidence

- Rewound internals: `a` (API singleton), `l` (packet registry), `ae` (packet buffer wrapper), `s`/`n`/`ad` (base packet classes), `z`/`aa`/`ab` (serverbound counterparts), `b`/`h`/`i`/`g`/`m`/`j`/`k` interfaces.
- `acq`: speed/BPS tracker (`Eq()` shown as “BPS” in `os.java:92`); also counts `C0APacketAnimation` timestamps. No name string.
- `acv`: holds/recreates `aon` (`ScaledResolution`) on world/resize events; no network role.
- `acz`: unused TPS calculation from `S03PacketTimeUpdate`; no name string.
- `add`: entity outline/occlusion renderer (`OpenGL` queries per entity UUID, toggled by `aua`); no network role.
- `adq`/`adz`: Moon ViaVersion platform classes, not Moon network code.
- `pv`/`px`/`py`/`pz`: ViaVersion pipeline/user-connection handlers.

`aiz` was in the requested list but is `BlockSlime`; `acq`/`acv`/`acz`/`add` are client utilities, not networking. They are reported here rather than forced into the network map.
