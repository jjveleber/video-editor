# Releasing Video Editor

Video Editor is released only through Bustle. Do not attach APKs to this repo's GitHub releases.

## Steps

1. Bump `versionCode` (always higher than the last published one) and `versionName` in `app/build.gradle.kts`.
2. Commit and push `main`.
3. Jeremy runs a dry run first:

       ~/projects/appstore/scripts/publish.sh ~/projects/android/video-editor --app video-editor --changelog "<what changed>" --dry-run

   Then the same command without `--dry-run`. Production asks for `yes`. `--app video-editor` is required for the first publish and harmless after that. The repo must have no uncommitted or untracked files.

## Rollback

There is no downgrade. Check out the old code, give it a new, higher `versionCode`, and publish it.

## Signing key

The key is `~/android-keys/videoeditor-release.jks` (passwords in `keystore.properties` in this repo, gitignored). It is backed up as described in `~/projects/appstore/docs/key-backup.md`. It never changes: a new key makes every installed copy show `Different key` in Bustle and blocks updates.
