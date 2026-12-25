package com.example.slx.sample

import com.hchen.superlyricx.plugin.api.AppHookContext
import com.hchen.superlyricx.plugin.api.AppHookPlugin
import com.hchen.superlyricx.plugin.api.LyricFormatHint
import com.hchen.superlyricx.plugin.api.SubmitOptions
import com.hchen.superlyricx.plugin.api.TimeoutPolicy

/**
 * Sample [AppHookPlugin] executed inside a declared music app process (e.g. Apple Music / Spotify).
 *
 * Demonstrates:
 * - Lazy host-provided DexKit (`context.dexKit`) with zero overhead when unused.
 * - Holding SuperLyricX's core pipeline while waiting for an asynchronous in-app lyric callback,
 *   with automatic fallback to core on timeout or miss.
 * - Submitting parsed/raw TTML lyrics to SuperLyricX (SuperLyricX remains the sole publisher).
 */
class SampleAppHookPlugin : AppHookPlugin {

    override fun onHookPackage(context: AppHookContext) {
        context.logger.i("SampleAppHookPlugin initialized in ${context.packageName} (${context.processName})")

        // Example: Lazy DexKit lookup (only loads libdexkit.so when `open()` is actually called)
        // context.dexKit.open(context.applicationInfo.sourceDir).use { bridge ->
        //     val method = bridge.findMethod { ... }.singleOrNull()
        //     ...
        // }

        // Example usage inside your hooked callback:
        // 1) When track starts loading lyrics asynchronously in the music app:
        //    context.bridge.holdTrack(context.packageName, timeoutMs = 3500L, TimeoutPolicy.FALLBACK_TO_CORE)
        //
        // 2) When the music app receives TTML / LRC lyrics:
        //    val meta = context.bridge.currentTrack() ?: return
        //    context.bridge.submitRawLyric(
        //        packageName = context.packageName,
        //        rawText = ttmlXml,
        //        format = LyricFormatHint.TTML,
        //        meta = meta,
        //        options = SubmitOptions(enableCoreOffsetCalibration = false, sourceLabel = "Apple TTML"),
        //    )
        //
        // 3) If the music app reports no lyrics for this track and user enabled fallback:
        //    if (context.config.getBoolean("fallback_to_core", true)) {
        //        context.bridge.releaseToCore(context.packageName)
        //    }
        @Suppress("UNUSED_VARIABLE")
        val unusedHint = LyricFormatHint.TTML
        @Suppress("UNUSED_VARIABLE")
        val unusedOptions = SubmitOptions()
        @Suppress("UNUSED_VARIABLE")
        val unusedPolicy = TimeoutPolicy.FALLBACK_TO_CORE
    }
}
