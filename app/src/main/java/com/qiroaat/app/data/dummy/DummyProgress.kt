package com.qiroaat.app.data.dummy

object DummyProgress {
    data class LetterProgress(
        val letterId: Int,
        val completed: Boolean = false,
        val unlocked: Boolean = false,
        val score: Int = 0
    )

    private val progress = mutableListOf(
        LetterProgress(letterId = 1, completed = true, unlocked = true, score = 90),
        LetterProgress(letterId = 2, completed = false, unlocked = true, score = 0),
        LetterProgress(letterId = 3, completed = false, unlocked = false, score = 0),
        LetterProgress(letterId = 4, completed = false, unlocked = false, score = 0),
        LetterProgress(letterId = 5, completed = false, unlocked = false, score = 0),
        LetterProgress(letterId = 6, completed = false, unlocked = false, score = 0),
        LetterProgress(letterId = 7, completed = false, unlocked = false, score = 0)
    )

    fun getProgress(): List<LetterProgress> = progress.toList()

    fun completeLetter(letterId: Int, score: Int) {
        val index = progress.indexOfFirst { it.letterId == letterId }
        if (index != -1) {
            progress[index] = progress[index].copy(completed = true, score = score)
            val nextIndex = index + 1
            if (nextIndex < progress.size) {
                progress[nextIndex] = progress[nextIndex].copy(unlocked = true)
            }
        }
    }
}
