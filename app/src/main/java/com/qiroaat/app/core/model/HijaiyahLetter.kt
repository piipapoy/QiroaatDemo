package com.qiroaat.app.core.model

data class HijaiyahLetter(
    val id: Int,
    val arabic: String,
    val latinName: String,
    val description: String,
    val dotCount: Int = 0,
    val dotPosition: DotPosition = DotPosition.NONE,
    val comparisonPairId: Int? = null
)

enum class DotPosition {
    NONE,
    ABOVE,
    BELOW,
    ABOVE_AND_BELOW
}
