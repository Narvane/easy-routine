package com.easyroutine.calendar.model

import java.time.LocalDate

data class SprintSlot(
    val id: String,
    val startDate: LocalDate,
    val endDate: LocalDate,
    val sprint: SprintCard
)
