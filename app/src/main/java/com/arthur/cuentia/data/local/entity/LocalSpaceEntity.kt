package com.arthur.cuentia.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "local_spaces")
data class LocalSpaceEntity(
    @PrimaryKey val id: String,
    val name: String,
    val isActive: Boolean = true,
    val createdAt: Long
)