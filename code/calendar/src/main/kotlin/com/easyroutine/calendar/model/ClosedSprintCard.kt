package com.easyroutine.calendar.model

import java.time.LocalDate

data class ClosedSprintCard(
    val id: String,
    override val name: String,
    override val startDate: LocalDate,
    override val endDate: LocalDate
) : SprintCard {
    override val status: SprintStatus = SprintStatus.CLOSED
}
