package moe.mikooo.core.model.synced.mapper

import moe.mikooo.core.model.karaoke.KaraokeLine
import moe.mikooo.core.model.karaoke.mapper.contentToString
import moe.mikooo.core.model.synced.SyncedLine

fun KaraokeLine.toSyncedLine(): SyncedLine {
    return SyncedLine(
        content = this.syllables.contentToString().trim(),
        translation = this.translation,
        start = this.start,
        end = this.end
    )
}
