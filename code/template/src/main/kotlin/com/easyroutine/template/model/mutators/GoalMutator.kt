package com.easyroutine.template.model.mutators

import com.easyroutine.template.model.Block
import com.easyroutine.template.model.Day
import com.easyroutine.template.model.Goal
import com.easyroutine.template.model.ScheduledGoal
import com.easyroutine.template.model.Sprint
import com.easyroutine.template.model.ids.GoalIdGenerator

object GoalMutator {
    private const val NEW_GOAL_DEFAULT_TITLE = "New goal"

    fun addGoalToBlock(
        sprint: Sprint,
        blockId: String
    ): Sprint = updateBlock(sprint, blockId) { block ->
        block.copy(
            blockGoals = block.blockGoals + Goal(
                id = GoalIdGenerator.next(sprint.goals, sprint.blocks),
                title = NEW_GOAL_DEFAULT_TITLE
            )
        )
    }

    fun addGoalToDay(
        sprint: Sprint,
        blockId: String,
        dayNumber: Int
    ): Sprint {
        require(dayNumber > 0) { "dayNumber must be greater than zero." }

        return updateBlock(sprint, blockId) { block ->
            require(dayNumber <= block.totalDays) {
                "dayNumber must be between 1 and ${block.totalDays} for block $blockId."
            }

            val goal = Goal(
                id = GoalIdGenerator.next(sprint.goals, sprint.blocks),
                title = NEW_GOAL_DEFAULT_TITLE
            )
            val existingDay = block.days.firstOrNull { it.dayNumber == dayNumber }
            val updatedDays = if (existingDay == null) {
                (block.days + Day(dayNumber = dayNumber, goals = listOf(goal)))
                    .sortedBy { it.dayNumber }
            } else {
                block.days.map { day ->
                    if (day.dayNumber == dayNumber) day.copy(goals = day.goals + goal) else day
                }
            }

            block.copy(days = updatedDays)
        }
    }

    fun setBlockGoalTitle(
        sprint: Sprint,
        blockId: String,
        goalId: String,
        title: String
    ): Sprint {
        require(title.isNotBlank()) { "Goal title cannot be blank." }

        return updateBlock(sprint, blockId) { block ->
            require(block.blockGoals.any { it.id == goalId }) {
                "Goal not found in block $blockId: $goalId"
            }
            block.copy(
                blockGoals = block.blockGoals.map { goal ->
                    if (goal.id == goalId) goal.withTitle(title) else goal
                }
            )
        }
    }

    fun setDayGoalTitle(
        sprint: Sprint,
        blockId: String,
        dayNumber: Int,
        goalId: String,
        title: String
    ): Sprint {
        require(dayNumber > 0) { "dayNumber must be greater than zero." }
        require(title.isNotBlank()) { "Goal title cannot be blank." }

        return updateBlock(sprint, blockId) { block ->
            require(dayNumber <= block.totalDays) {
                "dayNumber must be between 1 and ${block.totalDays} for block $blockId."
            }

            val day = block.days.firstOrNull { it.dayNumber == dayNumber }
                ?: error("Day not found in block $blockId: $dayNumber")
            require(day.goals.any { it.id == goalId }) {
                "Goal not found on day $dayNumber in block $blockId: $goalId"
            }

            val updatedDays = block.days.map { currentDay ->
                if (currentDay.dayNumber == dayNumber) {
                    currentDay.copy(
                        goals = currentDay.goals.map { goal ->
                            if (goal.id == goalId) goal.withTitle(title) else goal
                        }
                    )
                } else {
                    currentDay
                }
            }

            block.copy(days = updatedDays)
        }
    }

    private fun updateBlock(
        sprint: Sprint,
        blockId: String,
        transform: (Block) -> Block
    ): Sprint {
        var found = false
        val updatedBlocks = sprint.blocks.map { block ->
            if (block.id == blockId) {
                found = true
                transform(block)
            } else {
                block
            }
        }

        require(found) { "Block not found: $blockId" }
        return sprint.copy(blocks = updatedBlocks)
    }

    private fun Goal.withTitle(newTitle: String): Goal = when (this) {
        is ScheduledGoal -> copy(title = newTitle)
        else -> Goal(
            id = id,
            title = newTitle,
            isCompleted = isCompleted,
            categoryId = categoryId,
            current = current,
            target = target
        )
    }
}
