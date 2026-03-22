package com.easyroutine.template.model.ids

import com.easyroutine.template.model.Block

object BlockIdGenerator {
    fun next(blocks: List<Block>): String {
        var number = blocks.size + 1
        var candidate = "block-$number"
        while (blocks.any { it.id == candidate }) {
            number += 1
            candidate = "block-$number"
        }
        return candidate
    }
}
