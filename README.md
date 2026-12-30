# Proxy Store Android (GitHub Actions Only - No Android Studio)

Upload all files from this ZIP into a GitHub repository (`main` branch).
GitHub Actions will automatically build `app-debug.apk` using Gradle 8.7 wrapper.

## Steps
1. Create a GitHub repository.
2. Upload/extract this ZIP to the repo root (keep `.github/workflows/android-build.yml` and `gradle/wrapper/`).
3. Go to **Actions** -> **Build Android APK** -> **Run workflow**.
4. Download **app-debug-apk** from **Artifacts**.
