package com.tugis.tugisenf.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.util.Date

@Entity(tableName = "calculations")
data class CalculationEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val calculationType: String, // "CABLE", "POWER", "MOTOR", "COMPENSATION", etc.
    val projectName: String = "",
    val description: String = "",
    val timestamp: Long = System.currentTimeMillis(),
    val inputParams: String, // JSON string of parameters
    val resultData: String,  // JSON string of results
    val isFavorite: Boolean = false
)

@Entity(tableName = "projects")
data class ProjectEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val projectName: String,
    val projectCode: String = "",
    val client: String = "",
    val location: String = "",
    val engineer: String = "",
    val createdDate: Long = System.currentTimeMillis(),
    val lastModified: Long = System.currentTimeMillis(),
    val description: String = "",
    val calculationIds: String = "[]" // JSON array of calculation IDs
)

@Entity(tableName = "materials")
data class MaterialEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val materialType: String, // "CABLE", "BREAKER", "MOTOR", "CAPACITOR", etc.
    val brand: String,
    val model: String,
    val specifications: String, // JSON
    val unitPrice: Double = 0.0,
    val currency: String = "TRY",
    val supplier: String = "",
    val notes: String = ""
)

class Converters {
    @TypeConverter
    fun fromTimestamp(value: Long?): Date? {
        return value?.let { Date(it) }
    }

    @TypeConverter
    fun dateToTimestamp(date: Date?): Long? {
        return date?.time
    }

    @TypeConverter
    fun fromStringList(value: String): List<String> {
        val listType = object : TypeToken<List<String>>() {}.type
        return Gson().fromJson(value, listType)
    }

    @TypeConverter
    fun fromListString(list: List<String>): String {
        return Gson().toJson(list)
    }
}

