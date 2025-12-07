package com.tugis.tugisenf.data.repository

import android.content.Context
import com.tugis.tugisenf.data.local.*
import kotlinx.coroutines.flow.Flow

class CalculationRepository(context: Context) {
    private val database = AppDatabase.getDatabase(context)
    private val calculationDao = database.calculationDao()
    private val projectDao = database.projectDao()
    private val materialDao = database.materialDao()

    // Calculation operations
    fun getAllCalculations(): Flow<List<CalculationEntity>> = calculationDao.getAllCalculations()

    fun getCalculationsByType(type: String): Flow<List<CalculationEntity>> =
        calculationDao.getCalculationsByType(type)

    fun getFavoriteCalculations(): Flow<List<CalculationEntity>> =
        calculationDao.getFavoriteCalculations()

    suspend fun getCalculationById(id: Long): CalculationEntity? =
        calculationDao.getCalculationById(id)

    suspend fun saveCalculation(calculation: CalculationEntity): Long =
        calculationDao.insertCalculation(calculation)

    suspend fun updateCalculation(calculation: CalculationEntity) =
        calculationDao.updateCalculation(calculation)

    suspend fun deleteCalculation(calculation: CalculationEntity) =
        calculationDao.deleteCalculation(calculation)

    suspend fun deleteAllCalculations() = calculationDao.deleteAllCalculations()

    // Project operations
    fun getAllProjects(): Flow<List<ProjectEntity>> = projectDao.getAllProjects()

    suspend fun getProjectById(id: Long): ProjectEntity? = projectDao.getProjectById(id)

    suspend fun saveProject(project: ProjectEntity): Long = projectDao.insertProject(project)

    suspend fun updateProject(project: ProjectEntity) = projectDao.updateProject(project)

    suspend fun deleteProject(project: ProjectEntity) = projectDao.deleteProject(project)

    // Material operations
    fun getAllMaterials(): Flow<List<MaterialEntity>> = materialDao.getAllMaterials()

    fun getMaterialsByType(type: String): Flow<List<MaterialEntity>> =
        materialDao.getMaterialsByType(type)

    suspend fun getMaterialById(id: Long): MaterialEntity? = materialDao.getMaterialById(id)

    suspend fun saveMaterial(material: MaterialEntity): Long = materialDao.insertMaterial(material)

    suspend fun updateMaterial(material: MaterialEntity) = materialDao.updateMaterial(material)

    suspend fun deleteMaterial(material: MaterialEntity) = materialDao.deleteMaterial(material)

    suspend fun deleteMaterialsByType(type: String) = materialDao.deleteMaterialsByType(type)

    // Initialize standard materials from catalog
    suspend fun initializeStandardMaterials() {
        val existingMaterials = materialDao.getAllMaterials()
        // Only initialize if empty
        // In real app, check if materials exist first
    }
}

