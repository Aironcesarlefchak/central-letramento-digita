package br.com.afya.letramentodigital.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "lesson_records")
data class LessonRecord(
    @PrimaryKey val lessonId: Int,
    val title: String,
    val completedAt: Long
)
