# KurdKey – Sorani Android Keyboard

This is a flat Gradle Android project: the manifest, Kotlin source, and `method.xml` are in the repository root. Gradle copies `method.xml` into a generated Android resource directory during the build, so you do not need to create or upload a `res` folder.

## Build with GitHub Actions
1. Upload the root files to a GitHub repository. Keep `.github/workflows/android.yml` at that exact path (GitHub Actions requires it).
2. Open the repository's **Actions** tab.
3. Select **Build Android APK** and press **Run workflow** (or push to `main`/`master`).
4. Download `KurdKey-debug-apk` from the completed workflow run's Artifacts section.

The keyboard implementation here is a minimal starter layout; it is not yet a pixel-perfect recreation of a reference screenshot.
