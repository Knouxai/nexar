package com.knoux.artstudio.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "projects")
data class ProjectEntity(
    @PrimaryKey val id: String,
    val title: String,
    val description: String?,
    val type: String, // "photo" or "video"
    val data: String, // JSON representation of project state
    val thumbnailPath: String?,
    val width: Int,
    val height: Int,
    val isSecure: Boolean,
    val createdAt: Long,
    val updatedAt: Long
)
