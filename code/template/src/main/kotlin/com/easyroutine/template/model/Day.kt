package com.easyroutine.template.model

data class Day(
    val dayNumber: Int,
    val goals: List<Goal> = emptyList(),
    val scheduledGoals: List<ScheduledGoal> = emptyList()
)
