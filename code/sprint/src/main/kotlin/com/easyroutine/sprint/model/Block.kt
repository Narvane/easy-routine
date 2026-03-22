package com.easyroutine.sprint.model

data class Block(
    val id: String,
    val templateBlockId: String? = null,
    val title: String,
    val startDay: Int,
    val endDay: Int,
    val days: List<Day> = emptyList()
)
