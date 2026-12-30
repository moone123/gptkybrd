# KurdKey Sorani — flat-root Android project

This layout keeps the Android project files at the repository root. There is no `app/` folder. The only required nested paths are `res/xml/` for Android input-method metadata and `.github/workflows/` for GitHub Actions.

## Build on GitHub from a phone
1. Create an empty GitHub repository.
2. Upload the contents of this ZIP to the repository root. Keep `.github/workflows/android.yml` and `res/xml/method.xml` at those exact paths.
3. Open **Actions** → **Build KurdKey APK** → **Run workflow**.
4. Download the `KurdKey-Sorani-debug-apk` artifact after the run succeeds.

This is an independent starter keyboard, not the original KurdKey app or a full feature-for-feature reproduction. It currently provides a basic Sorani/English Android keyboard.
