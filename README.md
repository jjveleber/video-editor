# Video Editor (Fire Max 11)

On-device video editor for Amazon Fire tablets (Fire OS 8 / Android 11+). Trim, split, delete sections, reorder, and merge clips, with undo. Exports H.264/AAC MP4 to `Movies/VideoEditor/`.

## Build

    export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
    ./gradlew :app:assembleDebug        # debug APK under app/build/outputs/apk/debug/
    ./gradlew :app:testDebugUnitTest    # JVM tests
    ./gradlew :app:connectedDebugAndroidTest   # needs an emulator or device on adb

The release build (`./gradlew :app:assembleRelease`) needs `keystore.properties` at the repo root. It is gitignored.

## Install

Install Bustle from https://apps.jeremyveleber.com, then install Video Editor from Bustle. Bustle keeps it up to date.

## First run

1. Open **Video Editor** and tap **New project**.
2. Tap **Add** and pick one or more videos. Add again any time to append more clips.
3. Edit on the timeline at the bottom: drag a clip's edge handles to trim it, tap **Split** to cut at the playhead, and select a clip and tap **Delete** to remove it. **Undo** and **Redo** step through your changes.
4. To reorder clips, tap **Arrange**. Every clip shows as a same-size card with its position and length, so long clips are as easy to move as short ones. Drag a card to a new spot, or tap a card to select it and use **Move left** or **Move right**. **Undo** works here too. Tap **Done** to go back to the editor. (You can also long-press a clip on the timeline and drag it, which is handy for short clips.)
5. Tap **Export**, then **Start**. You can leave the app while it works: a notification shows "Exporting video" with progress, then "Export complete" when done (or "Export failed" with the reason).
6. Exported videos are saved to **Internal storage > Movies > VideoEditor** on the tablet, named by date and time (for example `VideoEditor_20261013_142004.mp4`). Tap **Open** in the export sheet, or find them later in the **Files** app. See [Finding your exported videos](docs/usage.md#finding-your-exported-videos).

Projects are saved automatically and listed on the home screen.

For a full walkthrough with screenshots, see the [usage guide](docs/usage.md).

## Uninstalling

Press and hold **Video Editor** in the app grid and tap **Uninstall** (or go to **Settings > Apps & Notifications > Manage All Applications > Video Editor > Uninstall**). This deletes your projects. Videos you already exported stay in **Movies/VideoEditor/**.
