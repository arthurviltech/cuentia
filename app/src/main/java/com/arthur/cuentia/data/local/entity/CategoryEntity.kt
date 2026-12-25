package com.arthur.cuentia.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.ColumnInfo

@Entity(
    tableName = "categories",
    indices = [Index(value = ["type", "isActive"])]
)
data class CategoryEntity(
    @PrimaryKey val id: String,
    val name: String,
    val type: String, // INCOME o EXPENSE
    @ColumnInfo(defaultValue = "''") val iconKey: String = "",
    val isActive: Boolean = true
)