package com.easyroutine.calendar.model

import java.time.LocalDate

sealed interface SprintCard {
    val status: SprintStatus
    val name: String
    val startDate: LocalDate
    val endDate: LocalDate
}
