package data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import androidx.room.Upsert
import data.local.model.CategoryListDb
import data.local.model.CategoryWithAllData
import data.local.model.ShoppingItemDb
import data.local.model.ShoppingListDb
import kotlinx.coroutines.flow.Flow

@Dao
interface ShoppingListDao {
    @Transaction
    @Upsert
    suspend fun upsertCategoryList(categoryList: CategoryListDb)
    @Transaction
    @Delete
    suspend fun deleteCategoryList(categoryList: CategoryListDb)

    @Transaction
    @Upsert
    suspend fun upsertShoppingList(shoppingList: ShoppingListDb)
    @Transaction
    @Delete
    suspend fun deleteShoppingList(shoppingList: ShoppingListDb)

    @Transaction
    @Upsert
    suspend fun upsertShoppingItem(shoppingItem: ShoppingItemDb)
    @Transaction
    @Delete
    suspend fun deleteShoppingItem(shoppingItem: ShoppingItemDb)

    @Transaction
    @Query("SELECT * FROM category_list")
    fun getCategoryWithAllData(): Flow<List<CategoryWithAllData>>

    @Transaction
    @Query("SELECT * FROM category_list")
    fun getCategoryLists(): Flow<List<CategoryListDb>>

    @Transaction
    @Query("SELECT * FROM shopping_lists WHERE id_category = :categoryId")
    fun getShoppingListsByCategory(categoryId: Int?): Flow<List<ShoppingListDb>>

    @Transaction
    @Query("SELECT * FROM shopping_items WHERE id_shopping_list = :listId")
    fun getItemsByList(listId: Int?): Flow<List<ShoppingItemDb>>
}