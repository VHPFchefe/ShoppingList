package presentation.home.domain.event

import presentation.home.domain.model.CategoryListUi
import presentation.home.domain.model.ShoppingItemUi
import presentation.home.domain.model.ShoppingListUi

sealed interface HomeEvent {

    // Category
    data class AddCategory(val categoryName: String): HomeEvent
    data class DeleteCategory(val category: CategoryListUi): HomeEvent
    data class ChangeCategoryName(val newCategoryName: String): HomeEvent
    object ShowDialogEditCategory: HomeEvent
    object DialogAddCategoryIsOpen: HomeEvent
    object HideDialogEditCategory: HomeEvent
    data class SelectCategory(val category: CategoryListUi): HomeEvent
    /*
    .
    .
    .
    .
    */
    // Shopping List
    data class AddShoppingList(val idCategory: Int): HomeEvent
    data class DeleteShoppingList(val shoppingList: ShoppingListUi): HomeEvent
    data class SetShoppingListName(val shoppingListUi: ShoppingListUi, val shoppingListName: String): HomeEvent
    data class EditShoppingListTitle(val isEditing: Boolean): HomeEvent
    data class SelectShoppingList(val shoppingList: ShoppingListUi): HomeEvent
    /*
    .
    .
    .
    .
    */
    // Shopping Item
    data class AddShoppingItem(val idShoppingList: Int, val shoppingItemUi: ShoppingItemUi? = null): HomeEvent
    data class EditShoppingItem(val shoppingItemUi: ShoppingItemUi): HomeEvent
    data class DeleteShoppingItem(val shoppingItemUi: ShoppingItemUi): HomeEvent
    data class MarkShoppingItem(val shoppingItemUi: ShoppingItemUi): HomeEvent
    data class IsEditShoppingItem(val isEditing: Boolean): HomeEvent
    data class SetShoppingItemName(val shoppingItemName: String): HomeEvent
    data class SetShoppingItemQuantity(val shoppingItemQuantity: Int): HomeEvent
    data class SetShoppingItemUnity(val shoppingItemUnity: String): HomeEvent
}