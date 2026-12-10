# Zero-width stroke regressions

SVG `stroke-width="0"` disables stroking. Android `Paint` instead treats width
zero as a hairline, so the renderer must skip stroke draw calls before handing
them to Canvas. Fill rendering and inherited styles must remain intact.

`ZeroWidthStrokeTest` exercises native Canvas bitmap rendering for zero-width
paths, non-scaling strokes and text, plus positive-width strokes, preserved fills
and a child's positive-width override of an inherited zero width.

With an Android device/emulator (API 9+, required by the existing support test
runner) connected:

```sh
./gradlew :androidsvg:connectedDebugAndroidTest \
  -Pandroid.testInstrumentationRunnerArguments.class=com.caverock.androidsvg.ZeroWidthStrokeTest
```

Compile the library and instrumentation APK without a device:

```sh
./gradlew :androidsvg:assembleRelease :androidsvg:assembleDebugAndroidTest
```

The test-only manifest permits merging the existing support test runner without
raising the production library's minimum SDK. The existing Robolectric test
dependency and legacy unit-test configuration are unchanged.
