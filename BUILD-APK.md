# Get an installable APK using GitHub Actions

This source project can be built in GitHub's cloud build runner. No Windows PC or local Android Studio is needed, but a GitHub account and one-time upload of this source project are required.

1. Create a new GitHub repository from your phone.
2. Upload the contents of this ZIP to the repository (keep the `.github/workflows/build-apk.yml` file).
3. Open the repository's Actions tab and run **Build SHG Android APK** (or push to `main`).
4. When the workflow succeeds, open the run, download the **SHG-debug-apk** artifact, and extract `app-debug.apk`.
5. On your Android phone, open the APK and allow installation from that source if Android asks.

This produces a debug APK for testing, not a Play Store release. It is not signed with a production release key. The app is still a UI prototype with sample listings; backend features are not live yet.
