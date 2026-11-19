![Reader's Launcher](docs/banner.png)

# Reader's Launcher

A black-and-white, text-only Android launcher in the spirit of the Light Phone. The home
screen is one fixed page of words: no icons, no colours, no wallpaper. Text tiles for apps
and categories, built-in tiles for the clock, weather, agenda, tasks and notes, two books a
swipe away. No ads, no tracking. Six languages.

## Key points

* Long press on empty space adds an app, a category or a widget; long press on a tile edits,
  moves or removes it. "Arrange tiles" drags rows into order.
* Swipe up for all apps with search, up and hold for the recently used apps (needs "usage
  access"), down for notifications. Double tap on empty space flips white on black.
* The page never scrolls: it is a fixed grid of cells, and adding is refused once it is full.
  More home pages can be added; a grid of 3 to 5 squares at the bottom holds the key apps.
* Swipe right or left past the pages for the two books: tap the right half to go forward, the
  left half to go back, long press for chapters, text size and the book text in sans-serif or
  serif (Literata). EPUB, MOBI (PalmDoc), FB2, text.
* The faces travel with the app: Roboto Light, Literata and Roboto Mono are in the APK, so the
  text looks the same on every device, whatever font the device has set.
* Either side can open a reading app instead (Kindle, Kobo…): settings → left / right of the home
  screen. For Kindle, paste the book's link or ASIN and the swipe opens that book where it was left
  (Kindle's own `kindle://` link, not a documented one; the app alone is opened if it stops working).
* Tiles for the sibling apps: tasks ([Reader's Tasks](https://github.com/funkypitt/readers-tasks-android)
  or Tasks.org), agenda, notes, book, recorder, recordings, mindful, food log, night filter, attention, and the Littré
  word of the day. Swipe a tile for the next item; + adds one. Any standard app widget fits too.
* Network is used for the weather only (MeteoSwiss in Switzerland, Open-Meteo elsewhere, no
  key). In Switzerland the weather tile has a third view, the day's chart: the temperature
  curve and the rain bars, hour by hour, as in the MeteoSwiss app. The launcher never talks
  to a task or calendar server itself.
* The whole configuration exports and imports as one JSON file, from the settings.
* Android does not let a launcher replace the system's recents view; the "open apps" text list
  is the closest thing available.

More detail: [docs/NOTES.md](docs/NOTES.md).

## Install


[<img src="docs/badge_obtainium.png" alt="Get it on Obtainium" height="48">](https://gallaz.ch/eink/#readers-launcher)

- **F-Droid** (recommended, updates arrive by themselves): add the repository from [gallaz.ch/eink](https://gallaz.ch/eink/#fdroid), or the address `https://funkypitt.github.io/fdroid-repo/repo` in F-Droid.
- **Obtainium**: tap the badge on the phone, or add `https://github.com/funkypitt/readers-launcher` in Obtainium.
- **APK**: attached to the [latest release](../../releases/latest). No automatic updates.

All three deliver the same file, with the same signature.

## Build

```
./gradlew assembleDebug        # app/build/outputs/apk/debug/app-debug.apk
```

Kotlin, Jetpack Compose (foundation only, no Material). minSdk 26, targetSdk 34.

## Licence

MIT. See `LICENSE` for the µLauncher attribution.

## Crédits / Credits

© 2026 Pierre Gallaz. Développé avec [Claude Code](https://claude.com/claude-code) (Anthropic).
Licence MIT, voir `LICENSE`.

© 2026 Pierre Gallaz. Developed with [Claude Code](https://claude.com/claude-code) (Anthropic).
MIT licence, see `LICENSE`.

## Captures d'écran

<img src="docs/screenshot-1.png" width="30%"> <img src="docs/screenshot-2.png" width="30%"> <img src="docs/screenshot-3.png" width="30%">
