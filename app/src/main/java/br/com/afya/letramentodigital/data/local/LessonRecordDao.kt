package br.com.afya.letramentodigital.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface LessonRecordDao {
    @Query("SELECT * FROM lesson_records ORDER BY completedAt DESC")
    fun observeAll(): Flow<List<LessonRecord>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(record: LessonRecord)

    @Query("UPDATE lesson_records SET title = :title WHERE lessonId = :id")
    suspend fun updateTitle(id: Int, title: String)

    @Query("DELETE FROM lesson_records WHERE lessonId = :id")
    suspend fun deleteById(id: Int)

    @Query("DELETE FROM lesson_records")
    suspend fun deleteAll()
}
