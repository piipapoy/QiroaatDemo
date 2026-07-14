package com.qiroaat.app.core.model

import java.util.UUID

data class SessionReport(
    val id: String = UUID.randomUUID().toString(),
    val letterLearned: String = "",
    val voiceScore: String = "",
    val tracingScore: Int = 0,
    val notes: String = "",
    val timestamp: Long = System.currentTimeMillis(),
    val severity: SeverityLevel = SeverityLevel.MODERATE
)
