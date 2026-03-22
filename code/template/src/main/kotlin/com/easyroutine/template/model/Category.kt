package com.easyroutine.template.model

import java.time.Instant

data class Category(
    val id: String,
    val name: String,
    val emoji: String,
    val colorHex: String? = null,
    val createdAt: Instant? = null
)
