package com.easyroutine.template.model

open class Goal(
    open val id: String,
    open val title: String,
    open val isCompleted: Boolean = false,
    open val categoryId: String? = null,
    open val current: Int = 0,
    open val target: Int = 1
)
