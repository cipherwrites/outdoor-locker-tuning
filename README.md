# outdoor-locker-tuning

Helps you pick a match threshold for the recipients from your own photos instead of guessing.

Sample-quality code written against the SDK's Kotlin reference. Pin the aar build you use.

## Recipes

### 1. Run it

Download the Android SDK from the FaceOnLive repo (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and copy the aar files into `app/libs/`. Request a licence with your device's machine code (`FaceSdk.machineCode(context)`), then add `face.license=...` to `local.properties`. Android Studio Hedgehog or newer with JDK 17. Open the project and wait for the sync. Use a physical device; liveness needs a real camera. Select a folder's worth of photos named `person_1.jpg`, `person_2.jpg`... and read the table.

### 2. Change the threshold

Edit `Policy.kt`. The match limit is 0.80 and liveness is 0.55. Move them in small steps and re-test with the same photos each time.

### 3. Adapt it to your own recipient flow

Opens the right locker for the person it was sent to, without a code. Change the strings and the decision callback; the engine calls stay the same. Lockers are outdoors, so glare and rain decide your accuracy. Keep a PIN fallback for those days.

### 4. Hook it up to something

The decision comes back as plain Kotlin, so wiring it to a door, a server or another screen is a few lines. For a complete verification service with documents, see https://github.com/faceonlive/idv-agent.

## Credit

FaceOnLive provides the engine ([Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)); this project is the use-case code on top of it.
