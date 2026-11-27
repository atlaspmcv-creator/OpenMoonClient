# Network / auth extra mappings

Scope: unmapped root-package classes reachable from `NetworkManager` (`bts`),
`NetHandlerLoginClient` (`asd`), `NetHandlerPlayClient` (`ase`), `MicrosoftAuth`
(`ax`), `AccountStorage` (`am`), `RewoundChannel` (`vn`), the `Clientbound*Packet`
classes and `ServerboundRegisterPacket` (`ac`). Output:
`maps/network-extra.json` (**52 entries**: 41 top-level + 11 inner classes/enums).

Names marked "role" below are role-certain descriptive names recovered from
structure/serialization, not from a name-bearing `toString()`. No target name is
already present in `mapping-merged.json` or `src-renamed/`.

## 1. Rewound packet system

`a` is the `rewound:*` API singleton; it owns the registry `l` and the ten
channel registrations (`a.java:29-43`). `b` is the mod-facing interface
implemented by `RewoundChannel` (`vn.java:15`, `a.java:103-115`).

| Obf | New name | Evidence |
|---|---|---|
| `a` | `RewoundAPI` | singleton `a()`, `register`/`subscribe`, `"Mod implementation already set"`, owns all `rewound:*` channels (`a.java:11-148`) |
| `b` | `RewoundMod` | interface `f()`, `a(m)`, `g()`; implemented by `RewoundChannel`; lifecycle/publish contract (`a.java:103-148`, `vn.java:15-53`) |
| `g` | `PacketHandler` | `@FunctionalInterface void handle(T extends j)` (`g.java`) |
| `h` | `PacketErrorHandler` | `@FunctionalInterface void b(d reason)` (`h.java`) |
| `i` | `PacketSubscription` | returned by `a.b(Class,g)`, accepts an error handler (`i.java`, `a.java:122-134`) |
| `j` | `ClientboundRewoundPacket` | marker extends `m`; used for every clientbound packet (`j.java`) |
| `m` | `RewoundPacket` | base packet: `a(ae)` writer + `h()` channel lookup (`m.java`) |
| `n` | `VersionedPacket` | **exact** `toString()`: `"VersionedPacket{version="` (`n.java:29`) |
| `s` | `VersionedClientboundPacket` | abstract `n implements j`, reads version then checks expected `t()` (`s.java:3-30`) |
| `ad` | `VersionedServerboundPacket` | abstract `n implements m`; base of all serverbound packets (`ad.java:3-23`) |
| `ae` | `RewoundPacketBuffer` | wraps Netty `ByteBuf`; VarInt/string/UUID/optional helpers (`ae.java:13-163`) |
| `l` | `RewoundPacketRegistry` | channel→registration map, clientbound/serverbound factories, `wantedPackets` (`l.java`) |
| `l$a` | `RewoundPacketRegistry$Registration` | **exact** `toString()`: `"Registration{clientboundClazz=..., serverboundClazz=...}"` (`l.java:112-114`) |
| `l$b` | `RewoundPacketRegistry$RegistrationBuilder` | fluent `a(...)/b(...)/q()` builder (`l.java:118-150`) |
| `c` | `StandardErrorReason` | enum implements `d`: `INTERNAL_SERVER_ERROR(2)`, `RATE_LIMITED(3)`, `INVALID_PACKET_VERSION(4)` (`c.java`) |
| `d` | `ErrorReason` | `int getId()`; implemented by `c` and `f` (`d.java`) |
| `e` | `ModAPIException` | **exact** `toString()`: `"ModAPIException{identifier=..., reason=...}"`; message `"Received error response ... from packet ..."` (`e.java:16-28`) |
| `f` | `UnknownErrorReason` | **exact** `toString()`: `"UnknownErrorReason{id="` (`f.java:14-15`) |

### z / aa / ab — decisive serverbound counterparts

`a.java:31-33` registers each channel's clientbound class first and its
serverbound class immediately after via the `.b(...)` builder (the builder branch
that fills the *serverbound* slots in `l$b`):

```
rewound:ping        q  -> ClientboundPingPacket        + aa
rewound:party_info  p  -> ClientboundPartyInfoPacket   + z
rewound:player_info r  -> ClientboundPlayerInfoPacket  + ab
```

The version constants match the clientbound counterparts exactly:

| Obf | New name | Version evidence |
|---|---|---|
| `aa` | `ServerboundPingPacket` | `super(1)`; `ClientboundPingPacket` is version 1 (`aa.java:4-7`, `ClientboundPingPacket.java:4-10`) |
| `z` | `ServerboundPartyInfoPacket` | `super(2)`; `ClientboundPartyInfoPacket` maximum version is 2 (`z.java:4-7`, `ClientboundPartyInfoPacket.java:10-18`) |
| `ab` | `ServerboundPlayerInfoPacket` | `super(1)`; `ClientboundPlayerInfoPacket` is version 1 (`ab.java:4-7`, `ClientboundPlayerInfoPacket.java:9-17`) |

The channel adjacency alone gives direction; the per-channel version match makes
the names decisive.

### Packet model inner classes

| Obf | New name | Evidence |
|---|---|---|
| `p$a` | `ClientboundPartyInfoPacket$PartyMember` | **exact** `toString()`: `"PartyMember{uuid=..., role=...}"` (`ClientboundPartyInfoPacket.java:142`) |
| `p$b` | `ClientboundPartyInfoPacket$PartyRole` | enum `LEADER, MOD, MEMBER` used as member `role` (`ClientboundPartyInfoPacket.java:146-152`) |
| `u$a` | `ClientboundGameFinishPacket$Outcome` | field `outcome`; values `WIN, LOSS, DRAW, CANCELLED, UNKNOWN` (`ClientboundGameFinishPacket.java:53`, `:100-116`) |
| `y$a` | `ClientboundPitEventsPacket$PitEvent` | **exact** `toString()`: `"PitEvent{id=..., name=..."` (`ClientboundPitEventsPacket.java:171`) |

## 2. Accounts

| Obf | New name | Evidence |
|---|---|---|
| `aq` | `AccountData` | serialized base: `"name"`, `"sessions"` (`Map<String, ar>`); stored as `Account.data` (`aq.java:5-10`, `Account.java:12-13`) |
| `ar` | `AccountSessionData` | serialized `"kills"`, `"deaths"`, `"playTime"`; value type of `sessions` (`ar.java:5-9`) |
| `at` | `MicrosoftAccountData` | `extends aq`, adds `"refreshToken"` and `"accessToken"`; the `MICROSOFT` data type (`at.java:4-9`, `AccountType.java:4`) |
| `ak` | `AccountFactory` | `a(name, access, refresh)` -> `at` + `Account(MICROSOFT)`; `i(name)` -> `aq` + `Account(CRACKED)` (`ak.java:4-11`) |
| `au` | `AccountLoginManager` | static add/login entry points; calls `MicrosoftAuth`, `CookieFileParser`, `AccountFactory`, account storage; `"Moon Cookie File Chooser"` (`au.java:19-116`) |
| `av` | `AccountDialog` | account add/direct-login panel: `"Add account"`, `"Direct login"`, Microsoft/cracked/cookie buttons (`av.java:27-29`, `:63`) |
| `av$a` | `AccountDialog$Mode` | enum `ADD, DIRECT` (`av.java:180-183`) |
| `aw` | `AccountManagerScreen` | `extends GuiScreen`; title `"Account Manager"`, `"Search accounts"`, account list/login/delete UI (`aw.java:25`, `:164`) |
| `ay` | `MicrosoftAuthGateway` | `HttpServer` on `localhost:42000`, handles OAuth redirect, builds `Session` (`ay.java:28-47`) |
| `az` | `CookieData` | `Map<String,String> cookies`; `bo()` builds the `Cookie:` header; populated by `CookieFileParser` (`az.java:5-10`, `CookieFileParser.java:23-25`) |

## 3. Microsoft / Xbox auth wire models

Endpoints and call flow are in `MicrosoftAuth.java:33-222`; each class below is a
Gson model whose serialization keys identify its role.

| Obf | New name | Serialization keys / call site |
|---|---|---|
| `bb` | `MinecraftLoginRequest` | body `{identityToken}` for `/authentication/login_with_xbox` (`bb.java:5-7`, `MicrosoftAuth.java:189-203`) |
| `bc` | `ProfileNameRequest` | body `{profileName}` for profile-name change (`bc.java:5-6`, `MicrosoftAuth.java:254-261`) |
| `bd` | `XboxAuthRequest` | `Properties`, `RelyingParty`, `TokenType`; user-auth request (`bd.java:5-9`) |
| `bd$a` | `XboxAuthRequest$Properties` | `AuthMethod`, `SiteName`, `RpsTicket` (`bd.java:33-40`) |
| `be` | `XstsAuthRequest` | `Properties`, `RelyingParty`, `TokenType`; XSTS request (`be.java:5-9`) |
| `be$a` | `XstsAuthRequest$Properties` | `UserTokens[]`, `SandboxId` (`be.java:33-39`) |
| `bf` | `OAuthTokenRequest` | form fields `client_id`, `code`/`refresh_token`, `grant_type`, `redirect_uri`, `scope` (`bf.java:3-16`) |
| `bg` | `FormBody` | abstract `bB()` form-body encoder; superclass of `bf` (`bg.java`) |
| `bj` | `OAuthTokenResponse` | `access_token`, `refresh_token` (`bj.java:5-8`) |
| `bk` | `XboxUserTokenResponse` | `Token` from `/user/authenticate` (`bk.java:5-6`) |
| `bl` | `XstsTokenResponse` | `Token`, `DisplayClaims` from `/xsts/authorize` (`bl.java:5-8`) |
| `bl$a` | `XstsTokenResponse$DisplayClaims` | `xui[]` array (`bl.java:31-35`) |
| `bl$a$a` | `XstsTokenResponse$DisplayClaims$Xui` | `uhs` user hash (`bl.java:50-54`) |
| `bh` | `MinecraftAccessTokenResponse` | `access_token` (`bh.java:5-6`) |
| `bi` | `MinecraftProfile` | `id`, `name` from `/minecraft/profile` (`bi.java:5-7`) |
| `bm` | `MinecraftAccountProfile` | tuple `UUID uuid`, `String username`, `bn tokens` built after profile fetch (`bm.java:5-7`, `MicrosoftAuth.java:206-222`) |
| `bn` | `AccountTokens` | `xAccessToken`, `accessToken`, `refreshToken` (`bn.java:3-5`) |

## 4. Existing-name verification (sample)

Checked against structure/strings; **no corrections**.

| Obf | Existing name | Confirmation |
|---|---|---|
| `bts` | `NetworkManager` | `extends SimpleChannelInboundHandler<Packet>`, `Channel`, Netty pipeline `timeout/splitter/decoder/...` (`NetworkManager.java:55`, `:110-116`) |
| `btt` | `NetworkSystem` | `ServerBootstrap`, endpoint list, owns `MinecraftServer` |
| `asd` | `NetHandlerLoginClient` | handles `S01EncryptionRequest` / `S02LoginSuccess`, calls `joinServer`, creates `NetHandlerPlayClient` (`NetHandlerLoginClient.java:42-82`) |
| `ase` | `NetHandlerPlayClient` | implements `INetHandlerPlayClient`, all `SxxPacket` handlers, `playerInfoMap` |
| `asg` | `OldServerPinger` | `pingDestinations`, `C01PacketPing`, 0xFE fallback (`OldServerPinger.java:42`, `:123`) |
| `ax` | `MicrosoftAuth` | OAuth/Xbox/XSTS/Minecraft-services endpoints and token chain (`MicrosoftAuth.java:33-222`) |
| `am` | `AccountStorage` | writes/reads `accounts.json` via Gson (`AccountStorage.java:12-62`) |
| `vn` | `RewoundChannel` | implements the rewound mod interface, filters `rewound:` custom payloads (`RewoundChannel.java:15-101`) |
| `ac` | `ServerboundRegisterPacket` | **exact** `toString()` `"ServerboundRegisterPacket{wantedPackets=..."`, ≤5 identifiers (`ServerboundRegisterPacket.java:9-20`, `:61`) |
| `bwf` / `bwg` | `S19PacketEntityHeadLook` / `S19PacketEntityStatus` | both class names exist in the MCP 1.8.9 jar; structures match (yaw byte vs `entityId` + `logicOpcode` byte) |

`ClientboundGameEventPacket` (`t`) is also confirmed by its own literal
`toString()` (`ClientboundGameEventPacket.java:69`).

## 5. Left unmapped / uncertain

| Obf | Why skipped |
|---|---|
| `k` | marker interface implemented by `ClientboundGameEventPacket`, `ClientboundLocationPacket`, `ClientboundPitEventsPacket`; used for requestable channel classes in `a.a(Class<? extends k>)`. No name-bearing string; role too generic to name safely. |
| `ew` | packet-derived velocity event (`new ew(vec, explosion, ...)` in `ase` S12/S27 handlers; publishes `adh` vector with horizontal/vertical cancel flags). Event domain, no name string; not a packet wrapper. |
| `ff` | S08 player-pos-look event (NoRotate). Already documented as unnamed in `notes/module-members.md:70`; no name string. |
| `adh` | 3-double vector/math helper used by `ew`; not networking. |
| `a$a` | private subscription implementation inside `RewoundAPI`; role clear but no need to expose an invented inner name. |
| `pc` | notification level enum (`SUCCESS/ERROR/INFO`); used by auth UI but belongs to notifications, not auth/network. |
| `adq`, `adz`, `pv`, `pw`, `px`, `py`, `pz` | ViaVersion platform/pipeline classes, not Moon network code. |
| `acq`, `acz`, `acv` | BPS/TPS/render utilities as recorded in `notes/native.md`; not networking. |
