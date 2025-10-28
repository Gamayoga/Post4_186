package com.yoga.post4_186

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

@Dao
interface DatakewarnegaraanDAO {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun insert(dataKewarganegaraan: Data_Kewarganegaraan)

    @Update
    fun update(dataKewarganegaraan: Data_Kewarganegaraan)

    @Delete
    fun delete(dataKewarganegaraan: Data_Kewarganegaraan)

    @Query("SELECT * FROM Data_Kewarganegaraan ORDER BY nik ASC")
    fun getAllData(): LiveData<List<Data_Kewarganegaraan>>

    @Query("DELETE FROM Data_Kewarganegaraan")
    fun deleteAll()
}
