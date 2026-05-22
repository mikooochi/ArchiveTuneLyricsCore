package moe.mikooo.core.exporter

import moe.mikooo.core.model.SyncedLyrics

interface ILyricsExporter {
    fun export(lyrics: SyncedLyrics): String
}