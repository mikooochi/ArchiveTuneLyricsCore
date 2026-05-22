package moe.mikooo.core.model.karaoke.mapper

import moe.mikooo.core.model.karaoke.KaraokeAlignment
import moe.mikooo.core.model.karaoke.KaraokeLine
import moe.mikooo.core.model.karaoke.KaraokeSyllable
import moe.mikooo.core.model.synced.SyncedLine


fun SyncedLine.toKaraokeLine(): KaraokeLine {
    return KaraokeLine.MainKaraokeLine(
        syllables = listOf(
            KaraokeSyllable(
                this.content,
                this.start,
                this.end
            )
        ),
        translation = this.translation,
        alignment = KaraokeAlignment.Unspecified,
        start = this.start,
        end = this.end
    )
}