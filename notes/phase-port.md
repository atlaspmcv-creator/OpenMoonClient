# Phase re-port from Adapt Advanced (2026-11-26)

## Source

`%TEMP%\opencode\adapt-decomp\ivory\PhaseModule.java` (decompiled from the real
`IvoryRecode-5.0.0.jar` inside the `Adapt` zip).

## Behavior (matches Adapt)

- Settings: mode `NcpApr2017`, distance (0.4-3.0, default 2.5), require-floor.
- Deliberate activation: sneak + forward against a cage wall, on ground, menu
  closed. Status text mirrors Adapt (Ready / Close menu / Stand on ground /
  Sneak + forward / Move against wall / Attempting / No exit in range /
  Floor required).
- Entry: scans 0.05-block steps up to `distance` along the look direction,
  finds the first free spot behind the wall, sends a C04 position 0.02 into
  the wall and moves locally (`clip`).
- Exit: the **next update** re-checks the destination block range and commits
  the clip to the free spot, then disables. Adapt spaces entry and exit one
  update apart so the server accepts both positions as separate moves — the
  earlier port sent both in the same tick, which is fixed now.
- Setback (S08PacketPlayerPosLook) sets `corrected` and Phase disables itself
  on the next update; world change disables too; Fly active disables Phase
  (Adapt checks its FlyModule).
- `clip` = C04PacketPlayerPosition + local setPosition + zero horizontal
  motion, exactly like Adapt.

## Moon-specific wiring

- Adapt's RotationUpdateEvent → Moon `TickEvent PRE` (one handler per update).
- Sneak is read physically (`org.lwjgl.input.e.kU` / `d.kR`), not via
  `KeyBinding.isKeyDown()`, because the `pressed` flag is unreliable for
  mouse binds in this client (same fix as Scaffold's RMB check).
- Deliberate deviation kept: the exit range check uses linear distance
  (`getDistance <= distance + 0.1`) where Adapt compares squared distance
  against a linear bound, which silently limited exits to ~1.6 blocks.

## Speed interaction

- On enable: Speed turns off if it was on.
- On disable: Speed turns back on only if it was on before — but only once the
  player is **fully out of the block** (`isFullyOutOfBlocks`: no block
  intersects the player's bounding box). If the escape was cancelled while the
  player was still inside the wall, the restore is held
  (`pendingSpeedRestore`) and fires on a later tick once they are clear.
  Re-enabling Phase clears the pending restore.

## Build state (2026-11-26)

- BUILD OK, 0 javac errors; VerifyRuntime PROBLEMS=0 (33 overlay classes).
- Bytecode: `lf` has `updateExit`, `isSneakKeyDown` (calls `e.kU`/`d.kR`),
  `restoreSpeed`, `isFullyOutOfBlocks`, `pendingSpeedRestore`.
- Live join test passed (local 1.8.9 server, no crash).
