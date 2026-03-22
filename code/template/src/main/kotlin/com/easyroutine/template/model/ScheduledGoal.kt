package com.easyroutine.template.model

data class ScheduledGoal(
    override val id: String,
    override val title: String,
    val startMinute: Int,
    val endMinute: Int,
    override val isCompleted: Boolean = false,
    override val categoryId: String? = null,
    override val current: Int = 0,
    override val target: Int = 1
) : Goal(
    id = id,
    title = title,
    isCompleted = isCompleted,
    categoryId = categoryId,
    current = current,
    target = target
)
