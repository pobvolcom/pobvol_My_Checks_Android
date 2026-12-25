package com.pobvol.mychecks.data.repository

import com.pobvol.mychecks.data.local.CategoryDAO
import com.pobvol.mychecks.data.local.CategoryEntity
import kotlinx.coroutines.flow.Flow

class CategoryRepositoryImpl(
    private val categoryDao: CategoryDAO
) : CategoryRepository {
    override fun getAllCategories(): Flow<List<CategoryEntity>> = categoryDao.getAllCategories()
    override fun getCategoriesByLanguage(language: String): Flow<List<CategoryEntity>> =
        categoryDao.getCategoriesByLanguage(language)

    override suspend fun getCategory(category: String, language: String): CategoryEntity? =
        categoryDao.getCategory(category, language)

    override suspend fun insertCategory(category: CategoryEntity): Long =
        categoryDao.insertCategory(category)

    override suspend fun deleteCategory(category: CategoryEntity) {
        categoryDao.deleteCategoryByName(category.id, category.category, category.language)
        if (category.title.isNotBlank()) {
            categoryDao.deleteCategoryByName(category.id, category.title, category.language)
        }
        categoryDao.deleteCategory(category)
    }

}
