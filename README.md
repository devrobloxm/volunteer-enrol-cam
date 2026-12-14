# Volunteer shift check-in (guided enrolment)

A guided capture screen that coaches the volunteer into a good enrolment photo before saving them.

Early and small. The flow works end to end in the sample, but expect rough edges.

## Run it

The SDK is not in this repo. Get it from FaceOnLive (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and put the aar in `app/libs/` (plus the capture module for the guided screen). Licence: ask FaceOnLive for a key for your machine code, then set `face.license=` in `local.properties`. Sync Gradle in Android Studio (JDK 17). Plug in an arm64 phone and run the `app` configuration. Tap *Start enrolment*, follow the oval, then fill in the name and the role on the review panel.

## Before you use this for real

- [ ] Get consent and write down how long you keep each volunteer's face
- [ ] Measure the threshold on your own devices and lighting (the numbers here are a first guess)
- [ ] Provide a path for people the camera fails; a face check should never be the only way in
- [ ] Remove `allowBackup`-style leaks: check where the gallery and logs end up on the device
- [ ] Re-test after every SDK update, and pin the aar version you ship
- [ ] Volunteers are in a hurry and in a good mood. Do not annoy them with strict settings for a low-stakes check.

## Credits

Built on the on-device FaceOnLive SDK ([Android SDK](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness SDK](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)). Nothing is uploaded for the check itself.

Want the document and the face checked together? That is what [idv-agent](https://github.com/faceonlive/idv-agent) is for.
