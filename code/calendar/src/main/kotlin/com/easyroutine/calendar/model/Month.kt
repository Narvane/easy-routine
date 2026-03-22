package com.easyroutine.calendar.model

import java.time.LocalDate
import java.time.YearMonth

data class Month(
    val value: YearMonth,
    val startDate: LocalDate,
    val endDate: LocalDate,
    val slots: List<SprintSlot> = emptyList()
)
