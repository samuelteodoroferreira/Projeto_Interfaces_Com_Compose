package br.edu.utfpr.trabalhofinal.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

@Dao
interface ContaDao {

    @Query("SELECT * FROM contas ORDER BY data DESC, id DESC")
    fun findAll(): List<ContaEntity>

    @Query("SELECT * FROM contas WHERE id = :id LIMIT 1")
    fun findById(id: Int): ContaEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insert(entity: ContaEntity): Long

    @Update
    fun update(entity: ContaEntity)

    @Delete
    fun delete(entity: ContaEntity)
}
