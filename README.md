# Keyboard Look (Fabric, Minecraft 26.3)

Look around with the keyboard. Client-side only.

| Action     | Default key |
|------------|-------------|
| Look left  | J           |
| Look right | L           |
| Look up    | I           |
| Look down  | K           |

All four are remappable in Options > Controls > Key Binds (section "Keyboard Look").
Turn speed (degrees per second) and "invert vertical" are in Mod Menu > Keyboard Look > Configure
(needs Cloth Config + Mod Menu), or edit `config/keyboardlook.properties`.

## Build / run
Requires JDK 25.

    ./gradlew runClient     # launch a dev client
    ./gradlew build         # jar ends up in build/libs/keyboardlook-1.0.0.jar (not the -sources one)

To play with it in your normal launcher: Fabric Loader 0.20.1+, Fabric API, and optionally Cloth Config + Mod Menu.

## Build online (no local setup)
Push this project to a GitHub repository. The workflow in `.github/workflows/build.yml` builds it on every push.
Open the repo's Actions tab, click the latest run, and download the "Artifacts" zip. The mod jar is inside
(use the one without `-sources` in its name).
