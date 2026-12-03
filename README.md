# RailReady Normal Reservation Auto-Fill Prototype

Android Studio project for testing an in-app WebView approach.

Flow:
1. Enter From, To, Journey Date, Class and Quota.
2. Tap START RESERVATION.
3. Official IRCTC opens inside the app.
4. The app attempts to fill visible From/To/Date/Class/Quota controls.
5. Verify the fields yourself before tapping Search.

Important:
- This is a prototype; IRCTC DOM changes can make the injection fail.
- It does not automate CAPTCHA, OTP, login security, payment, or other security controls.
- Do not store or hard-code IRCTC passwords in this prototype.
- IRCTC may restrict or change behavior for embedded browsers/WebViews.


## Phone-only APK build

This project includes a GitHub Actions workflow at `.github/workflows/build-apk.yml`.

After uploading the project to a GitHub repository:
1. Open the repository on GitHub.
2. Open **Actions**.
3. Select **Build RailReady APK**.
4. Tap **Run workflow** (or push to `main`).
5. When the run finishes, open the completed run.
6. Under **Artifacts**, download `RailReady-Normal-debug`.
7. Extract the ZIP and install `app-debug.apk` on your Android phone.

This produces a debug APK for testing. It is not a Play Store release build and is not signed for production distribution.

The app still does not bypass CAPTCHA, OTP, login security, or payment controls.
