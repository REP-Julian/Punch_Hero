# Punch_Hero

Morphe patches for **Punch Hero** (`com.gamevil.punchhero.glo` v1.3.8, `arm64-v8a`).

## Patches (`v1.0.10`)

- **Punch Hero | Zero Cost Shop & Upgrades** (`default = true`) — Forces `ShopItemInfo.get_coin()` to `0`.
- **Punch Hero | Unlock All Costumes & Sets** (`default = true`) — Forces `ShopItemInfo.get_hide()` to `false`, `ShopItemInfo.get_purchased()` to `true`, `SetItemInfo.get_purchased()` to `true`, and `SaveData.IsItemPurchased(int)` to `true`.
- **Punch Hero | Unlock All Arcade Boxers** (`default = false`) — Forces `BoxerData.get_unlocked()` to `true`.

## Release Assets

> **Note:** The unpatched 64-bit (`arm64-v8a`) APK (`punch-hero-1-3-8-arm64.apk`) is attached directly to the [v1.0.10 GitHub Release](https://github.com/REP-Julian/Punch_Hero/releases/tag/v1.0.10) because the original Punch Hero APK was 32-bit (`armeabi-v7a`) and had to be converted to 64-bit (`arm64-v8a`) for modern devices and these patches.

- `patches-1.0.10.mpp` — Compiled Morphe patches bundle.
- `punch-hero-1-3-8-arm64.apk` — Unpatched, signed 64-bit (`arm64-v8a`) base APK.
