package com.easyroutine.template.model.mutators

import com.easyroutine.template.model.Block
import com.easyroutine.template.model.Sprint
import com.easyroutine.template.model.ids.BlockIdGenerator

object BlockMutator {
    private const val NEW_BLOCK_DEFAULT_TITLE = "New block"
    private const val NEW_BLOCK_DEFAULT_TOTAL_DAYS = 7

    fun addBlock(sprint: Sprint): Sprint {
        val newBlock = Block(
            id = BlockIdGenerator.next(sprint.blocks),
            title = NEW_BLOCK_DEFAULT_TITLE,
            totalDays = NEW_BLOCK_DEFAULT_TOTAL_DAYS
        )
        return sprint.copy(blocks = sprint.blocks + newBlock)
    }

    fun removeBlock(
        sprint: Sprint,
        blockId: String
    ): Sprint {
        require(sprint.blocks.size > 1) { "Sprint must have at least one block." }
        require(sprint.blocks.any { it.id == blockId }) { "Block not found: $blockId" }
        return sprint.copy(blocks = sprint.blocks.filterNot { it.id == blockId })
    }

    fun setBlockTitle(
        sprint: Sprint,
        blockId: String,
        title: String
    ): Sprint {
        require(title.isNotBlank()) { "Block title cannot be blank." }
        return updateBlock(sprint, blockId) { block ->
            block.copy(title = title)
        }
    }

    fun setBlockTotalDays(
        sprint: Sprint,
        blockId: String,
        totalDays: Int
    ): Sprint {
        require(totalDays > 0) { "Block totalDays must be greater than zero." }
        return updateBlock(sprint, blockId) { block ->
            block.copy(totalDays = totalDays)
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
}
