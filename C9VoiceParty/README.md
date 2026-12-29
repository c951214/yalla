# C9 Voice Party — Android starter project

This is an Android Kotlin starter/prototype, **not a finished Yalla Ludo-equivalent app**. It provides a branded launch screen and navigation placeholders only. Online rooms, real-time voice, multiplayer games, accounts, gifting balances, payments, Royal/VIP entitlements, moderation and admin services are not implemented or connected.

## Build
- Open this folder in Android Studio (or upload the repository to a supported Android build workflow).
- Use JDK 17 and Android Gradle Plugin 8.7.3.
- Let Gradle sync, then build the `app` debug APK.

## Required production integrations
1. Firebase Authentication + Firestore/Realtime Database + Storage + FCM.
2. A real-time voice provider (Agora/LiveKit or equivalent), token service, room authorization and moderation.
3. Authoritative multiplayer game server for Ludo/Domino/Jackaroo; never trust client-side dice, balances or results.
4. Google Play Billing for digital goods/subscriptions; server-side purchase verification and refunds.
5. Admin console, abuse reporting, blocking, privacy policy, age/content controls and security rules.

## Supplied art
The supplied crown and small UI PNGs are copied into `app/src/main/res/drawable-nodpi/`. They are user-provided assets; confirm you have rights to use them in a public release.

## Important
Do not publish this prototype as a completed online game. It has no backend, no voice transport, no real purchases and no multiplayer game logic yet.
