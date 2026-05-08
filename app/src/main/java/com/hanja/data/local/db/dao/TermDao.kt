package com.hanja.data.local.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.hanja.data.local.entity.TermEntity

@Dao
interface TermDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTerm(term: TermEntity)

    @Query("SELECT * FROM terms WHERE id = :termId")
    suspend fun getTermById(termId: Long): TermEntity?

    @Query("SELECT * FROM terms")
    suspend fun getAllTerms(): List<TermEntity>

    @Query("DELETE FROM terms")
    suspend fun deleteAllTerms()
}