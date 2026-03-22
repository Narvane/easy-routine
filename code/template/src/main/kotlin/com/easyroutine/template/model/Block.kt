package com.easyroutine.template.model

data class Block(
    val id: String,
    val title: String,
    val totalDays: Int,
    val blockGoals: List<Goal> = emptyList(),
    val days: List<Day> = emptyList()
) {
    init {
        require(totalDays > 0) { "Block.totalDays must be greater than zero." }
    }
}
