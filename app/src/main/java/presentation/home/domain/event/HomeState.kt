package presentation.home.domain.event

import androidx.compose.runtime.Immutable
import presentation.home.domain.model.CategoryListUi
import presentation.home.domain.model.ShoppingItemUi
import presentation.home.domain.model.ShoppingListUi

@Immutable
data class HomeState(
    // Category
    val categoriesUi: List<CategoryListUi> = emptyList(),
    val categoryName: String = "",
    val selectedCategory: CategoryListUi? = null,
    val isLoadingCategory: Boolean = false,
    val isEditingCategory: Boolean = false,
    val isDialogCategoryOpen: Boolean = false,

    // ShoppingList
    val selectedShoppingList: ShoppingListUi? = null,
    val shoppingListName: String = "",
    val isEditingShoppingListTitle: Boolean = false,

    // ShoppingItem
    val newItem: ShoppingItemUi = ShoppingItemUi(
        name = "Novo item",
        quantity = 0,
        unity = "un",
        isChecked = false,
        idShoppingList = 0,
        idShoppingItem = null
    ),
    val shoppingItemName: String = "",
    val isEditShoppingItem: Boolean = false
)
