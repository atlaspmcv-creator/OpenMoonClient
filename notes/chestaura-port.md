# ChestAura re-verified against Adapt Advanced (2026-11-26)

## Source

`%TEMP%\opencode\adapt-decomp\ivory\ChestAuraModule.java` (decompiled from the
real `IvoryRecode-5.0.0.jar` inside the `Adapt` zip).

## Result

The existing port already matches the real Adapt source line-for-line
(settings, world-change reset, one-chest-at-a-time pacing with the 30-tick
open timeout, `onPlayerRightClick` with `EnumFacing.DOWN`, swing or
C0APacketAnimation, line-of-sight check). No code change was needed.

## Deliberate improvements kept over Adapt

1. `onPlayerRightClick`'s return value is checked; a chest that could not be
   clicked is skipped instead of remembered as opened (Adapt marks it opened
   and never retries it).
2. The radius uses real block distance (Adapt compares squared distance
   against the linear radius, so "radius 4" actually searched ~2 blocks).
3. Double chests: opening one half marks the other half too, so the same
   container is not re-opened after the GUI closes.

## Build state (2026-11-26)

- No source change in this pass; ChestAura ships unchanged in the 33-class
  overlay and VerifyRuntime reports PROBLEMS=0.
