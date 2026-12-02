package br.com.afya.letramentodigital.data.repository

import br.com.afya.letramentodigital.data.local.LessonRecord
import br.com.afya.letramentodigital.data.local.LessonRecordDao
import br.com.afya.letramentodigital.data.remote.RemotePost
import br.com.afya.letramentodigital.data.remote.TipApi
import kotlinx.coroutines.flow.Flow

class LearningRepository(
    private val dao: LessonRecordDao,
    private val api: TipApi
) {
    val completedLessons: Flow<List<LessonRecord>> = dao.observeAll()
    suspend fun completeLesson(id: Int, title: String) =
        dao.insert(LessonRecord(id, title, System.currentTimeMillis()))
    suspend fun renameRecord(id: Int, title: String) = dao.updateTitle(id, title)
    suspend fun removeRecord(id: Int) = dao.deleteById(id)
    suspend fun clearHistory() = dao.deleteAll()
    suspend fun loadCommunityContent(): List<RemotePost> = api.getCommunityContent()
}
