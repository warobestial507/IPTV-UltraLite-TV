package com.nuvio.tv.ui.screens.player.audiosync.asr

import java.io.File

/** The on-device speech model is deliberately not packaged in UltraLite. */
internal class SherpaSpeechToText(
    modelDir: File,
    threads: Int,
    lowMemory: Boolean = false,
) : SpeechToText, AutoCloseable {
    val modelFormat = AsrModelFiles.format(modelDir)
    override fun transcribe(samples: FloatArray): List<Pair<Double, String>> = emptyList()
    override fun close() = Unit

    companion object {
        private const val SAMPLE_RATE = 16_000

        /** BPE pieces starting with "▁" (or a space) begin a new word. */
        fun mergeTokens(tokens: Array<String>, timestamps: FloatArray): List<Pair<Double, String>> {
            val words = ArrayList<Pair<Double, String>>()
            val current = StringBuilder()
            var start = 0.0
            for (i in tokens.indices) {
                val token = tokens[i]
                val startsWord = token.startsWith('▁') || token.startsWith(' ') || current.isEmpty()
                if (startsWord) {
                    if (current.isNotEmpty()) words += start to current.toString()
                    current.setLength(0)
                    start = timestamps.getOrElse(i) { 0f }.toDouble()
                }
                current.append(token.trimStart('▁', ' '))
            }
            if (current.isNotEmpty()) words += start to current.toString()
            return words
        }
    }
}
