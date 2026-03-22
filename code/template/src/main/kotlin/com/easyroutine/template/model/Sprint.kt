package com.easyroutine.template.model

import com.easyroutine.template.model.mutators.BlockMutator
import com.easyroutine.template.model.mutators.GoalMutator

data class Sprint(
    val id: String?,
    val name: String,
    val blocks: List<Block>,
    val goals: List<Goal>
) {
    init {
        require(blocks.isNotEmpty()) { "Sprint must have at least one block." }
        require(blocks.all { it.totalDays > 0 }) { "All blocks must have totalDays greater than zero." }
    }

    fun totalDays(): Int = blocks.sumOf { it.totalDays }

    fun addBlock(): Sprint = BlockMutator.addBlock(this)

    fun removeBlock(blockId: String): Sprint = BlockMutator.removeBlock(this, blockId)

    fun setBlockTitle(
        blockId: String,
        title: String
    ): Sprint = BlockMutator.setBlockTitle(this, blockId, title)

    fun setBlockTotalDays(
        blockId: String,
        totalDays: Int
    ): Sprint = BlockMutator.setBlockTotalDays(this, blockId, totalDays)

    fun addGoalToBlock(blockId: String): Sprint = GoalMutator.addGoalToBlock(this, blockId)

    fun addGoalToDay(
        blockId: String,
        dayNumber: Int
    ): Sprint = GoalMutator.addGoalToDay(this, blockId, dayNumber)

    fun setBlockGoalTitle(
        blockId: String,
        goalId: String,
        title: String
    ): Sprint = GoalMutator.setBlockGoalTitle(this, blockId, goalId, title)

    fun setDayGoalTitle(
        blockId: String,
        dayNumber: Int,
        goalId: String,
        title: String
    ): Sprint = GoalMutator.setDayGoalTitle(this, blockId, dayNumber, goalId, title)

    companion object {
        private const val DEFAULT_BLOCK_ID = "block-1"
        private const val DEFAULT_BLOCK_TITLE = "Week 1"
        private const val DEFAULT_BLOCK_TOTAL_DAYS = 7

        fun createNew(
            name: String = "",
            goals: List<Goal> = emptyList()
        ): Sprint {
            val defaultBlock = Block(
                id = DEFAULT_BLOCK_ID,
                title = DEFAULT_BLOCK_TITLE,
                totalDays = DEFAULT_BLOCK_TOTAL_DAYS
            )

            return Sprint(
                id = null,
                name = name,
                blocks = listOf(defaultBlock),
                goals = goals
            )
        }

        fun rehydrate(
            id: String,
            name: String,
            blocks: List<Block>,
            goals: List<Goal> = emptyList()
        ): Sprint {
            require(id.isNotBlank()) { "Sprint id cannot be blank." }
            require(blocks.isNotEmpty()) { "Sprint must have at least one block." }

            return Sprint(
                id = id,
                name = name,
                blocks = blocks,
                goals = goals
            )
        }
    }
}
