package presentation.home.domain.model

data class ShoppingItemUi (
    val idShoppingItem: Int?,
    val idShoppingList: Int,
    val name: String,
    val quantity: Int,
    val unity: String,
    val isChecked: Boolean
)

