package com.qiroaat.app.data.dummy

import com.qiroaat.app.core.model.DotPosition
import com.qiroaat.app.core.model.HijaiyahLetter

object DummyLetters {
    val letters = listOf(
        HijaiyahLetter(
            id = 1,
            arabic = "اَ",
            latinName = "A",
            description = "Alif dengan fathah dibaca A",
            dotCount = 0,
            dotPosition = DotPosition.NONE,
            comparisonPairId = 2
        ),
        HijaiyahLetter(
            id = 2,
            arabic = "بَ",
            latinName = "Ba",
            description = "Ba punya satu titik di bawah",
            dotCount = 1,
            dotPosition = DotPosition.BELOW,
            comparisonPairId = 3
        ),
        HijaiyahLetter(
            id = 3,
            arabic = "تَ",
            latinName = "Ta",
            description = "Ta punya dua titik di atas",
            dotCount = 2,
            dotPosition = DotPosition.ABOVE,
            comparisonPairId = 2
        ),
        HijaiyahLetter(
            id = 4,
            arabic = "ثَ",
            latinName = "Tsa",
            description = "Tsa punya tiga titik di atas",
            dotCount = 3,
            dotPosition = DotPosition.ABOVE,
            comparisonPairId = 3
        ),
        HijaiyahLetter(
            id = 5,
            arabic = "جَ",
            latinName = "Ja",
            description = "Ja punya satu titik di bawah",
            dotCount = 1,
            dotPosition = DotPosition.BELOW,
            comparisonPairId = 6
        ),
        HijaiyahLetter(
            id = 6,
            arabic = "حَ",
            latinName = "Ha",
            description = "Ha tidak punya titik",
            dotCount = 0,
            dotPosition = DotPosition.NONE,
            comparisonPairId = 5
        ),
        HijaiyahLetter(
            id = 7,
            arabic = "خَ",
            latinName = "Kha",
            description = "Kha punya satu titik di atas",
            dotCount = 1,
            dotPosition = DotPosition.ABOVE,
            comparisonPairId = 6
        )
    )

    fun getLetter(id: Int): HijaiyahLetter = letters.first { it.id == id }

    fun getComparisonLetter(id: Int): HijaiyahLetter? {
        val letter = getLetter(id)
        return letter.comparisonPairId?.let { getLetter(it) }
    }
}
