package com.arthur.cuentia.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "accounts",
    foreignKeys = [
        ForeignKey(
            entity = LocalSpaceEntity::class,
            parentColumns = ["id"],
            childColumns = ["spaceId"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index(value = ["spaceId"]),
        Index(value = ["spaceId", "isDefault"])
    ]
)
data class AccountEntity(
    @PrimaryKey val id: String,
    val spaceId: String,
    val name: String,
    val type: String, // CASH, BANK, OTHER_NON_CREDIT, CREDIT_CARD
    val openingBalanceMinor: Long,
    val openingDate: String, // YYYY-MM-DD
    val allowNegativeBalance: Boolean = true,
    val isActive: Boolean = true,
    val isDefault: Boolean = false,
    val createdAt: Long
)