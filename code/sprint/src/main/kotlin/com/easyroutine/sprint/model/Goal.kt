package com.easyroutine.sprint.model

import java.time.Instant

open class Goal(
    open val id: String,
    open val templateGoalId: String? = null,
    open val title: String,
    open val categoryId: String? = null,
    open val isChecked: Boolean = false,
    open val checkedAt: Instant? = null,
    open val note: String? = null
)
