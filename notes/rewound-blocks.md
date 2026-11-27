# Rewound Blocks — NCP scaffold pacing module (2026-11-26)

## What it is

A new EXPLOIT module ("Rewound Blocks", class `RewoundBlocks`) that lets the
stock Scaffold bridge at up to ~2x the vanilla rate against NoCheatPlus
3.15.x by pacing placements inside NCP's fastplace envelope.

## Research basis (verified against the June-2017 NCP source line)

- `checks.blockplace.fastplace.limit = 22` over `ActionFrequency(2, 1000)`
  — 22 blocks per rolling two-second window (~11/s sustained ceiling).
- `fastplace.shortterm`: 6 per 10 server ticks (500 ms) — the 7th in any
  window trips.
- Actions `cancel vl>100 log:...` — bare `cancel` cancels **from VL 0**;
  the ops-visible log only appears at VL>100.
- Buckets increment **before** the verdict, so cancelled placements still
  count: over-limit spam self-locks. Never retry through a trip; the only
  true reset is abstaining ~2.1 s.
- No packet resets the counters (verified full reset/skip matrix): dig,
  held-slot, entity action, window, payload, teleport, respawn, world change
  and relog all do nothing for blockplace data. **Pacing is the bypass.**
- Only server-accepted `BlockPlaceEvent`s count; face-255 use-item C08s and
  interactable-block clicks never reach the counter.
- NoSwing needs a `C0APacketAnimation` before every placement (vanilla
  order), cancel@0.
- `combined.improbable` is feed-only from blockplace (0.5/pass, level 300);
  FastPlace never calls Improbable.check, so pure bridging can't be
  cancelled by it — but a concurrent KillAura shares the budget.
- Vanilla right-click bridging is ~5/s (200 ms cooldown); 2x = ~10/s fits
  the default envelope with margin (5 per 10 ticks, 20 per 2 s).

## Module behavior

- Intercepts every outgoing `C08PacketPlayerBlockPlacement` with a real
  face (0-5). If the pacer allows, the packet passes untouched; otherwise
  it is cancelled (`f(true)`) and queued.
- Queued placements are replayed one per tick through the raw send path
  (`sendQueue.m(...)`, invisible to the event bus) with a silent
  `C0APacketAnimation` immediately before, so NoSwing always sees a swing.
- Pacer windows mirror NCP: jittered interval = 200 ms / speed multiplier
  (default 2.0x, range 1.0-2.5), ≤ 6 per 500 ms, ≤ 20 per 2 s (vs NCP's 6
  and 22 — margin on the sustained window).
- "Only with Scaffold" (default on) gates pacing to when Scaffold Walk is
  enabled; helper placements from other modules (face 255) pass untouched.
- "Auto setup Scaffold" (default on): while Rewound Blocks is enabled it
  sets Scaffold's sprint mode to Normal (vanilla sprint) and move fix off,
  remembering the previous values and restoring them on disable.
- Queue cap of 16; state cleared on toggle.

## Integration

- Registered in `ClientInitializer` after Disabler:
  `new RewoundBlocks("RewoundBlocks", "Rewound Blocks", "Paces scaffold
  placements into NoCheatPlus's limits for ~2x bridging", EXPLOIT)`.
- Build: BUILD OK 1,572 classes; VerifyRuntime PROBLEMS=0 (34 overlay
  classes).
- Note: Moon's stock scaffold already bypasses the vanilla right-click
  cooldown (places via the per-tick `ec` event, up to 3/tick ≈ 60/s), which
  is exactly why the pacer is needed.

## Moving-side + blinding confirmation (final agent pass)

- NCP never reads the client's onGround bit for moving checks; ground is a
  server-side scan. The single ordering rule — the C08 for block B before the
  C03 that first stands on B — is satisfied by the module's replay timing
  (held placements go out at tick-start PRE, before that tick's movement
  packet), so at most one benign air-move ever occurs.
- Vanilla sprint passes SurvivalFly outright (assumeSprint + 2 s grace,
  allowance ~0.2873/move vs vanilla ~0.26-0.28); food ≥ 6 required.
- No packet resets or blinds NCP 3.15.x's blockplace data (full matrix
  verified across all agents): dig, held slot, entity action, window,
  payload, teleport, respawn, relog — all no-ops. The folklore techniques
  are busted in code; invalid enum ids just kick the client.
- Between any two C08s on the wire there is always a C0A (the scaffold's
  own swing for pass-through placements, the module's silent swing for
  replayed ones), satisfying NoSwing's one-swing-per-place rule.
- Combat coupling: at 10 places/s the Improbable 60 s budget sits at exactly
  300 — pure bridging never invokes Improbable.check, but if KillAura runs
  alongside, keep total feed under the cliff.
- Live check: client joined the Spigot 1.8.8 + real NCP 3.15.2-SNAPSHOT
  server cleanly, zero violations in the log.

## Test-server caveats (from the environment agent)

- `ncp-server\plugins\NoCheatPlus-3.15.1-RC-b1084.jar` was a broken
  Cloudflare HTML stub — the real jar is being built from upstream source
  (commit 51d24d1a, 3.15.2-SNAPSHOT, the exact code line the workspace's
  NCP_3153 notes model).
- OP players bypass ALL NCP checks (plugin.yml permissions default to OP):
  the live test must use a non-op name.
- No ProtocolLib on the server → NCP's packet-level `checks.net.*` layer is
  entirely inactive; only event-based checks run.
- Server: Spigot 1.8.8, port 25565, offline mode, flat world; client joins
  via the parameterized AutoJoin harness (defaults match).
