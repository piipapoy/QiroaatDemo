package com.qiroaat.app.core.model

data class ChildProfile(
    val name: String = "",
    val ageGroup: AgeGroup = AgeGroup.AGE_7_8
)

enum class AgeGroup(val label: String) {
    AGE_7_8("7-8 Tahun"),
    AGE_9_10("9-10 Tahun"),
    AGE_11_12("11-12 Tahun")
}
