package com.easyroutine.sprint.model

import java.time.LocalDate

data class Day(
    val id: String,
    val dayNumber: Int,
    val date: LocalDate? = null,
    val status: DayStatus = DayStatus.PENDING,
    val goals: List<Goal> = emptyList(),
    val scheduledGoals: List<ScheduledGoal> = emptyList()
)
