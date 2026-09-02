# Gym turnstile (offline queue and sync)

## The problem

Members look at the tablet on the turnstile and the gate opens on a match. Lighting swings a lot between early morning and evening, so enrol members under both if you can.

## What this does

Works with no signal at the front turnstile and syncs decision results to your server whenever a connection appears.

Each decision goes into a small SQLite outbox. A WorkManager `CoroutineWorker` posts pending rows to your endpoint when the network is available, backs off on failure, and deletes rows only after a 2xx. Only the result and ids are sent, never an image.

Face matching and liveness come from the FaceOnLive Android SDK, so the images never leave the phone: [Face-Recognition-SDK-Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android).

## Try it

1. Download the Android SDK from the FaceOnLive repo (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and copy the aar files into `app/libs/`.
2. Request a licence with your device's machine code (`FaceSdk.machineCode(context)`), then add `face.license=...` to `local.properties`.
3. Open the folder in Android Studio (Hedgehog or newer, JDK 17) and let Gradle sync.
4. Use a physical device; liveness needs a real camera.
5. Identify a photo with airplane mode on, then turn it off and watch the queue drain.

## FAQ

**Can two people share one membership?**
Not by design. Each enrolled face is its own record, and enrolment runs the SDK's duplicate check, so a second near-identical face gets flagged.

**What if the same row is posted twice?**
It can happen. Every row has a stable id, so de-duplicate on the server.

## More from FaceOnLive

When you outgrow a single on-device check, [idv-agent](https://github.com/faceonlive/idv-agent) is the FaceOnLive reference for the complete identity-verification flow. More on-device and server SDKs are at https://solutions.faceonlive.si.
