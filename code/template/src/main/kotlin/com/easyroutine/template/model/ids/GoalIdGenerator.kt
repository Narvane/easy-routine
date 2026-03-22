package com.easyroutine.template.model.ids

import com.easyroutine.template.model.Block
import com.easyroutine.template.model.Goal

object GoalIdGenerator {
    fun next(
        sprintGoals: List<Goal>,
        blocks: List<Block>
    ): String {
        val usedGoalIds = buildSet {
            sprintGoals.forEach { add(it.id) }
            blocks.forEach { block ->
                block.blockGoals.forEach { add(it.id) }
                block.days.forEach { day ->
                    day.goals.forEach { add(it.id) }
                }
            }
        }

        var number = usedGoalIds.size + 1
        var candidate = "goal-$number"
        while (candidate in usedGoalIds) {
            number += 1
            candidate = "goal-$number"
        }
        return candidate
    }
}
