package com.easyroutine.sprint.model

import java.time.Instant
import java.time.LocalDate

data class Sprint(
    val id: String,
    val template: TemplateRef,
    val name: String,
    val status: Status = Status.IN_PROGRESS,
    val startDate: LocalDate,
    val currentDayNumber: Int = 1,
    val totalDays: Int,
    val blocks: List<Block> = emptyList(),
    val createdAt: Instant,
    val completedAt: Instant? = null
) {
    data class TemplateRef(
        val templateId: String,
        val templateVersion: Int? = null,
        val templateName: String
    )
}
