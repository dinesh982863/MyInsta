# MyInsta

A social media Android app built with Jetpack Compose featuring an Instagram-inspired UI.

## Features

### PostCard Component
- **Double-tap to like** — Tap the image to trigger a heart animation overlay
- **Image carousel** — Swipe through multiple images with dot indicators and page counter
- **Caption expand/collapse** — "more"/"less" toggle for long captions
- **Story-style profile ring** — Instagram-style gradient ring around profile pictures
- **Timestamp display** — Relative time display ("2h", "1d", "3w")
- **Shimmer loading placeholder** — Animated skeleton UI while images load
- **Like animation** — Scale animation on like button press
- **Heart burst overlay** — White heart animation on double-tap
- **Comment bottom sheet** — Modal bottom sheet with sample comments and input field
- **Share intent** — Native Android share sheet integration
- **Save/Bookmark** — Toggle save state with filled/outlined icons

## Tech Stack

- **Language:** Kotlin
- **UI:** Jetpack Compose + Material3
- **Architecture:** Single Activity
- **Min SDK:** 24
- **Target SDK:** 34

## Building

```bash
./gradlew assembleDebug
```

## Project Structure

```
app/src/main/java/com/example/myinsta/
├── MainActivity.kt
└── ui/theme/
    ├── Theme.kt
    └── ui/
        ├── PostCard.kt          # Main post card with all features
        ├── CommentBottomSheet.kt # Comment section
        ├── ShimmerEffect.kt     # Loading placeholder
        └── FeedScreen.kt        # Main feed with sample data
```
