package com.gongfu.recoverycompanion.logs.domain.model

data class LogEntry(
    val id: Long,
    val timestamp: Long,
    val title: String,
    val description: String,
    val trigger: String,
    val location: String,
    val intensityLevel: Int,
    val bodyResponse: String,
    val outcome: OutcomeType
)

enum class OutcomeType(val code: Int) {
    SLIP(0),
    SUCCESS(1),
    NEUTRAL(2);

    companion object {
        fun fromCode(code: Int): OutcomeType =
            entries.firstOrNull { it.code == code} ?: NEUTRAL
    }
}
