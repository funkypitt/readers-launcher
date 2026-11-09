# Privacy policy — Reader's Launcher

*Last updated: 8 November 2026*

Reader's Launcher (`com.freedomfighter.readerslauncher`) is published by Pierre Gallaz. It is a text-only home screen for Android: a column of app names and small text widgets, with a very plain book reader beside it. It is free, has no ads, no account and no tracking.

## Data the app collects

None. The app does not collect, store or transmit any personal data, and it contains no analytics, advertising or crash-reporting library.

## Network use

The app itself never talks to a server of the publisher. The network is used only by the weather tile, if you add one:

- for a Swiss place, the place name is turned into a postcode by swisstopo (api3.geo.admin.ch) and the forecast comes from MeteoSwiss (app-prod-ws.meteoswiss-app.ch);
- elsewhere, the place name is looked up and the forecast fetched from Open-Meteo (geocoding-api.open-meteo.com, api.open-meteo.com).

Each request carries only the coordinates or the place name, nothing else, and is made at most every 30 minutes while the tile is shown. Without a weather tile the app never connects to anything.

## Data kept on the phone

Your home screen (tiles, categories, hidden or renamed apps, settings), the weather cache and the books you load stay in the app's private storage on the phone. They are deleted when the app is uninstalled. Android's own backup may copy the home screen and settings (not the book files) to the Google account configured on the phone; that is controlled by the phone's backup settings, not by the app. You can also export the home screen as a file through the share menu, only when you ask.

The tiles that show a word of the day, an agenda, tasks, notes, a book, a recording or a mindfulness session read them from the apps installed on the phone (Le Littré, the calendar, Tasks.org or Reader's Tasks, Reader's Notes, Reader's Books, Reader's Recorder, Reader's Mindful Tool, Reader's Night Filter, Reader's Attention). Nothing leaves the phone.

## Permissions

- **Query all packages**: a home screen must list every app installed in order to show and launch it.
- **Usage access** (optional, granted in the system settings): only for the "open apps" list reached by swiping up and holding, which shows the apps used in the last six hours. The app reads nothing else from usage statistics and does not keep them.
- **Location** (coarse, optional): only if you let the weather tile find your place instead of typing it.
- **Calendar** (optional): only if you add the agenda tile, which shows the next event.
- **Bind app widgets**: to show standard widgets of other apps on the home screen, as any home screen does.
- **Expand status bar**: a swipe down opens the notification shade.
- **Request to delete packages**: the "uninstall" entry in an app's menu, which opens the system's own confirmation.
- **Internet**: the weather tile described above.

## Children

The app is not directed at children and collects no data from anyone.

## Contact

Pierre Gallaz — pierregallaz@gmail.com

Source code: https://github.com/funkypitt/readers-launcher
