package com.example.smartnotesai.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notes")
data class Note(
    @PrimaryKey val id:Int =0,
    val content:String,
    val summary:String?=null
)
