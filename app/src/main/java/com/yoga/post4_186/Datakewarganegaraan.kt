package com.yoga.post4_186



import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "data_kewarganegaraan")
data class Data_Kewarganegaraan(
    @PrimaryKey val nik: String,
    @ColumnInfo val namalengkap: String,
    @ColumnInfo val kabupaten: String,
    @ColumnInfo val kecamatan: String,
    @ColumnInfo val RT: Int,
    @ColumnInfo val RW: Int,
    @ColumnInfo val jeniskelamin: String,
    @ColumnInfo val status: String
)