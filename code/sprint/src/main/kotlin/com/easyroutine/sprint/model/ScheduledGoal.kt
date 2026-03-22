package com.easyroutine.sprint.model

import java.time.Instant

data class ScheduledGoal(
    override val id: String,
    override val templateGoalId: String? = null,
    override val title: String,
    val startMinute: Int,
    val endMinute: Int,
    override val categoryId: String? = null,
    override val isChecked: Boolean = false,
    override val checkedAt: Instant? = null,
    override val note: String? = null
) : Goal(
    id = id,
    templateGoalId = templateGoalId,
    title = title,
    categoryId = categoryId,
    isChecked = isChecked,
    checkedAt = checkedAt,
    note = note
)
