# Scaffold: reverted to Moon's stock module (2026-11-26)

## Current state

Scaffold Walk is Moon 4.1.0's own decompiled module again
(`src-buildable/ScaffoldWalk.java`, obf class `lg`). The Adapt Advanced port
was removed after in-game testing; its helpers are parked in
`attic-scaffold-adapt/`.

One intentional addition on top of stock:

- **On enable:** Step (`jh`) and Speed (`je`) are turned off if they were on.
- **On disable:** each is restored only if it was on before Scaffold
  (`restoreStepAndSpeed()`, same pattern as Flight's Speed handling).

Stock behavior otherwise: edge detection, search radius, silent block switch,
tower modes, sprint modes, keep-Y, Breezly pattern, safe-walk modes, sneak
features, rotations (Calculated / Bruteforce / Backwards / Static / Economic),
miss-click / double-click chance, raytrace, block counter color.

## Build verification

- Full root build: **BUILD OK, 1,570 class files, 0 javac errors**.
- Reverse remap: `lg` + `lg$a..f` (the original inner enums), names match the
  untouched jar so `lt`/`ls`/`ma`/`mb` keep linking.
- Overlay: **21 classes** (`ag`, `lg`+inners, `lb`, `ky`, `iz`, `lf`, `aal`,
  `AutoPotion`, `ChestAura`).
- `VerifyRuntime`: **PROBLEMS=0**.
- Live test: joined local 1.8.9 server, stayed alive, no crash.
- `C:\Users\user\Downloads\Moon-Adapt-client.jar` updated (same bat).

## Adapt history (for reference only)

The full Adapt decompile and port notes are still in:
`%TEMP%\opencode\adapt-decomp\ivory\` and `attic-scaffold-adapt/`.
Nothing from that port is compiled or overlaid now.

## Later additions (2026-11-26)

- **Keep Y on RMB** setting (`keep-y-on-press`, default on): the stock "Maintain
  same y" only freezes the placement height while the use-item key is held.
  When it is not held, the tower gate treats Keep Y as off, so holding space
  towers normally. The RMB state is read the way Moon's own `ThePit` reads it —
  negative key codes go through `org.lwjgl.input.e.kU(keyCode + 100)` (physical
  mouse button), keyboard binds through `org.lwjgl.input.d.kR(keyCode)` —
  because `KeyBinding.isKeyDown()` (the `pressed` field) is not reliable for
  mouse binds in this client.
- **Tower mode "Vanilla"** (`AdaptVanillaTower`): Adapt's vanilla tower state
  machine, driven from the update event (`ev.a.BEFORE`) so it ticks every
  player update — standing still or moving.
- **Client renamed to "Moon x Adapt"**: window title (`ClientInitializer`) and
  the HUD watermark default (`HUD`). HUD and AccountLoginManager are now in the
  overlay set (33 classes total).

