package com.meshchat.domain.model

import java.util.UUID

data class Identity(
    val id: String = UUID.randomUUID().toString(),
    val pseudonym: String,
    val displayName: String = pseudonym,
    val createdAt: Long = System.currentTimeMillis()
)
