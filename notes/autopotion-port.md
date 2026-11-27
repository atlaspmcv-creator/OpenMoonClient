# AutoPotion port (Adapt Advanced -> Moon Client 4.1.0)

Target: `moon-deobf/src-buildable/AutoPotion.java`
Source: `buildcopy/recode/src/ivoryrecode/AutoPotionModule.java`

## Settings

| Moon setting | Default | Meaning |
|---|---:|---|
| `heal` | true | Instant Health splash while missing health |
| `regen` | true | Regeneration when not already active |
| `speed` | false | Speed when not already active |
| `strength` | false | Strength when not already active |
| `resistance` | true | Resistance when not already active |
| `instant` | false | Ignore the health band |
| `min-health` | 1 | Lower bound, raw health points (0-20) |
| `max-health` | 14 | Upper bound, raw health points (0-20) |
| `delay` | 500 ms | Minimum time between actions |
| `combat-only` | true | Require combat |
| `inventory` | true | Allow inventory-to-hotbar splash throws |
| `use-drinkable` | false | Drink a positive potion as a last resort |

`min-health`/`max-health` are hidden while `instant` is on, matching Adapt.

## Registration

`ClientInitializer` was not touched. Register with the standard Moon four-argument constructor, for
example:

```java
moduleManager.add(new AutoPotion(
   "AutoPotion", "Auto Potion", "Throws and drinks potions automatically", ModuleCategory.COMBAT));
```

## Behaviour

- **Potion filter**: `ItemPotion`, splash/drinkable metadata must match, effects must be non-empty, every
  effect must be non-harmful, and at least one effect must be wanted. A potion with a good and a harmful
  effect is rejected.
- **Effect wants**: Heal only while below max health; Regen/Speed/Strength/Resistance only while the
  corresponding effect is not active. Per-effect retry windows: 1 s for Instant Health, 3 s for the others.
- **Health band**: never at full health; otherwise `min-health <= health <= max-health`. `instant` bypasses
  the band (but Heal still requires missing health).
- **Ground rules**: in the air the ground must be within 3 blocks; in all cases a solid block must be
  within 6 blocks below the feet. Throws are skipped while Flight, LongJump, Phase, or Blink is enabled.
- **Action order**: hotbar splash -> inventory splash -> drinkable (if enabled). At most one action per
  tick and no action within `delay`.
- **Throw rotation**: `ev` PRE at `Priority.LOWEST` sets the outgoing pitch to 90 while preserving the
  yaw chosen by KillAura/other rotation modules. The throw is sent in `ev` POST, after the tick's
  `C03PacketPlayer`. If a higher-priority module cancelled the PRE event, the throw is aborted and any
  inventory swap is undone.
- **Hotbar throw**: held-slot spoof via `PlayerControllerMP.syncCurrentPlayItem()` so the controller's
  tracked slot stays in sync; packet order is `C09(slot)`, `C08(stack)`, `C09(restore)`.
- **Inventory throw**: `windowClick(windowId, inventorySlot, hotbarSlot, 2, player)` swaps the potion into
  a spare hotbar slot; it is thrown from there and swapped back in the same tick. Empty hotbar slots are
  preferred, a non-sword slot is the fallback, and a sword is never used.
- **Inventory safety**: on swap-back, an item that arrived in the source slot during the switch (a pickup)
  is dropped with mode 4/button 1 instead of being carried into the hotbar.
- **Drinkable fallback**: sets the hotbar slot, calls `PlayerControllerMP.sendUseItem` (sends `C09` if
  needed, `C08`, and starts the client use animation), waits for `isUsingItem()` to finish, then restores
  the held slot.
- **Disable**: restores the held slot after a drink, swaps an inventory potion back, and resets the state.

## Gaps / deviations from Adapt

1. **Combat detection.** Moon's `KillAura` does not expose its current target. `combat-only` therefore
   accepts: recent damage (`hurtTime > 0` or `getLastAttackerTime() > 0`), or KillAura enabled plus a
   visible living entity (armor stands excluded) within 6 x 3 x 6 blocks. This is broader than Adapt's
   "KillAura is enabled and has a target".
2. **No outgoing packet buffer.** Moon has no `OutgoingPacketBuffer` or AntiVoid hold-state equivalent.
   Blink is treated as a packet-holding movement module and blocks throws entirely. AntiVoid's packet
   modes are not detected; the 6-block ground check covers the void case.
3. **ChestTpAura.** Moon has no ChestTpAura module, so that part of Adapt's movement guard is absent.
4. **Sword safety.** Adapt's `swapTarget` scores empty (3) > non-sword (2) > sword (1), so it can move a
   sword if every other hotbar slot is a sword. The port never uses a sword and skips the inventory path
   in that case.
5. **Dead code.** Adapt's unused `freeHotbarButton` and `isKeeper` helpers were not ported.
6. **Packet visibility.** `send()` uses `NetHandlerPlayClient.addToSendQueue`, so Moon's `PacketEvent`
   still sees the packets. Unlike Adapt's buffer-aware send, a module that cancels the `C08` can leave
   `lastThrow` set even though the throw was dropped; the retry windows limit the resulting spam.
7. **Same-tick inventory swap and throw.** As in Adapt, the potion is swapped in, thrown, and swapped
   back in the same tick. If the server consumes the splash potion before processing the swap-back, the
   client can briefly show a ghost potion until the next slot update.
8. **Drink completion.** Completion is detected through the client's `isUsingItem()` state; no explicit
   `C07` release packet is sent. Restoring the held slot sends `C09`, which cancels the server-side use.
9. **World change.** A pending inventory swap is discarded without a swap-back because the old inventory
   is no longer valid.
10. **HUD.** Adapt's `getHudInfo()` has no direct Moon equivalent; the module suffix shows
    `Throwing` / `Drinking` instead.

## Compile check

Compiled with JDK 27 (`javac 27`) against `client-renamed.jar` plus the Moon 4.1.0 libraries:

```
javac -proc:none -encoding UTF-8 -cp "client-renamed.jar;<moon libraries>" \
      -d build/autopotion-check src-buildable/AutoPotion.java
```

Result: **exit 0**, no errors or `AutoPotion.java` warnings. (`-Xlint:all` only reported dangling
library-path entries already present in the local Moon library folder.) The full project build was not
run.
