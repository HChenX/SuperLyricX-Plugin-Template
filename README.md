# SuperLyricX Plugin Template

Official `.slxp` plugin development template for [SuperLyricX](https://github.com/HChenX/SuperLyricX).

## Core Principles

- **Non-APK Format (`.slxp`)**: Standard ZIP container holding `manifest.json`, `classes.dex`, optional `assets/`, optional `icon.webp`/`icon.png`, and `META-INF/SHA256SUMS`.
- **Organic Engine Interaction**: SuperLyricX never forces a fixed strategy on your plugin. Inside your plugin you can freely:
  1. Exclusively provide lyrics (`ResolveResult.Handled` / `bridge.submitLyric`).
  2. Dynamically fall back to SuperLyricX's built-in online + audio recognition pipeline (`ResolveResult.Proceed` / `bridge.releaseToCore`).
  3. Invoke SuperLyricX's built-in online lyric fetcher on demand (`core.fetchOnlineLyrics`) to compare or merge translations.
  4. Enable SuperLyricX's built-in offset calibration on your plugin's lyrics (`SubmitOptions(enableCoreOffsetCalibration = true)`).
  5. Hold core resolution briefly while waiting for an asynchronous in-app lyric callback (`bridge.holdTrack(timeoutMs, TimeoutPolicy.FALLBACK_TO_CORE)`).
  6. Clean/enrich noisy metadata and delegate everything else to core (`ResolveResult.Proceed(TrackOverride(...))`).
- **Single Publisher Architecture**: Plugins **never** register or broadcast directly to `SuperLyricApi` v3/v4. Plugins submit lyrics and decisions to SuperLyricX, which arbitrates priority/epochs and acts as the sole publisher.
- **Lazy `DexKit` Included in Host**: Declare `compileOnly("org.luckypray:dexkit:2.3.1")` and call `context.dexKit.open(context.applicationInfo.sourceDir)` + `context.dexKit.cacheFor(...)` — `libdexkit.so` is provided by SuperLyricX and loaded lazily with zero overhead when unused.

## Quick Start

1. Click **Use this template** on GitHub.
2. Edit `slxp-plugin-manifest.json` (`id`, `name`, `kind`, `targetPackages`, `entries`, `settingsSchema`).
3. Implement `LyricResolverPlugin` and/or `AppHookPlugin` under `src/main/kotlin/`.
4. Build your `.slxp` package:

```bash
./gradlew packageSlxp
```

The output `.slxp` archive and `.sha256` checksum are written to `build/outputs/slxp/`.

5. Test locally in SuperLyricX via **Plugins -> Top-right `+` (Import `.slxp`)**.
6. Push a Git tag (e.g. `v1.0.0`) to trigger `.github/workflows/release.yml`, then open a PR to [HChenX/SuperLyricX-Plugins](https://github.com/HChenX/SuperLyricX-Plugins) to list your plugin in the store.
