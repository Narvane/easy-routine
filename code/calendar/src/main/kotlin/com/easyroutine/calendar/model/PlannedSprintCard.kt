package com.easyroutine.calendar.model

import java.time.LocalDate

data class PlannedSprintCard(
    val id: String?,
    override val name: String,
    override val startDate: LocalDate,
    override val endDate: LocalDate,
    val kind: PlannedKind
) : SprintCard {
    override val status: SprintStatus = SprintStatus.PLANNED
}
