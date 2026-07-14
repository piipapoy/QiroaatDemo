package com.qiroaat.app.data.dummy

import com.qiroaat.app.core.model.SessionReport
import com.qiroaat.app.core.model.SeverityLevel

object DummyReports {
    private val reports = mutableListOf(
        SessionReport(
            id = "1",
            letterLearned = "Alif",
            voiceScore = "Baik",
            tracingScore = 90,
            notes = "Anak sudah bisa mengenali bentuk Alif dengan baik",
            severity = SeverityLevel.MILD
        ),
        SessionReport(
            id = "2",
            letterLearned = "Ba",
            voiceScore = "Cukup",
            tracingScore = 75,
            notes = "Masih perlu latihan membedakan titik bawah Ba dengan Ta",
            severity = SeverityLevel.MODERATE
        )
    )

    fun getReports(): List<SessionReport> = reports.toList()

    fun addReport(report: SessionReport) {
        reports.add(0, report)
    }

    fun getLatestReport(): SessionReport? = reports.firstOrNull()
}
