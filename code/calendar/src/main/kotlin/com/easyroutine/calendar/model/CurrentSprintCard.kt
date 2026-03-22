package com.easyroutine.calendar.model

import java.time.LocalDate

data class CurrentSprintCard(
    val id: String,
    override val name: String,
    override val startDate: LocalDate,
    override val endDate: LocalDate,
    val currentDayNumber: Int,
    val totalDays: Int
) : SprintCard {
    override val status: SprintStatus = SprintStatus.CURRENT
}
