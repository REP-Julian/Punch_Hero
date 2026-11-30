# Punch_Hero

Morphe patches for **Punch Hero** (`com.gamevil.punchhero.glo` v1.3.8, `arm64-v8a`).

## Patches (`v1.0.10`)

- **Punch Hero | Zero Cost Shop & Upgrades** (`default = true`) — Forces `ShopItemInfo.get_coin()` to `0`.
- **Punch Hero | Unlock All Costumes & Sets** (`default = true`) — Forces `ShopItemInfo.get_hide()` to `false`, `ShopItemInfo.get_purchased()` to `true`, `SetItemInfo.get_purchased()` to `true`, and `SaveData.IsItemPurchased(int)` to `true`.
- **Punch Hero | Unlock All Arcade Boxers** (`default = false`) — Forces `BoxerData.get_unlocked()` to `true`.

## Unavailable Game Mechanics (Legacy Servers Offline)

Punch Hero (`1.3.8`) was originally built against Cocosoft / Gamevil online services that are no longer active. Because of that, server-dependent features are unavailable:

- **Event League (`EventLeagueManager`)** — Live event schedules, event banners, and event rewards are fetched from remote servers and cannot be loaded offline. Event-league costumes and sets are unlocked directly in the shop by the **Unlock All Costumes & Sets** patch.
- **Gacha Shop (`GachaHelper` / `CocoGacha`)** — Remote gacha shop listings and pulls require the live Cocosoft gacha server and cannot be fetched or purchased.
- **In-Game Notices (`CocoNotice`)** — Notice feeds point to `coconotice.cocosoft.co.kr/notice_v1`, which is offline.
- **Online Leaderboards, Ads & IAP (`GamevilHelper`)** — Legacy Gamevil social/leaderboard, ad, and in-app purchase services are no longer reachable.

Offline single-player modes (Arcade, Career / World Series leagues, Training, and Shop customization) work normally.

## Release Assets

- `patches-1.0.10.mpp` — Compiled Morphe patches bundle.
- `punch-hero-1-3-8-arm64.apk` — Unpatched, signed 64-bit (`arm64-v8a`) base APK (converted from the original 32-bit `armeabi-v7a` v1.3.8 release).
