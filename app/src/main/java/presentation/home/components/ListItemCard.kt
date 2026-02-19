package presentation.home.components

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import presentation.home.domain.event.HomeEvent
import presentation.home.domain.event.HomeState
import presentation.home.domain.model.ShoppingItemField
import presentation.home.domain.model.ShoppingItemUi
import presentation.home.domain.model.ShoppingListUi
import presentation.theme.AppColors

@Composable
fun ListItemCard(
    shoppingListUi: ShoppingListUi,
    modifier: Modifier = Modifier,
    state: HomeState,
    onEvent: (HomeEvent) -> Unit
) {
    val focusManager = LocalFocusManager.current
    val context = LocalContext.current
    val focusRequester = remember { FocusRequester() }
    var newShoppingListName by remember {
        mutableStateOf(state.selectedShoppingList?.name?: state.shoppingListName)
    }
    var textValidation = ""

   Surface(
        modifier = modifier
            .background(AppColors.Transparent)
            .clip(MaterialTheme.shapes.extraLarge)
    ){
        Column (
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth()
                .background(AppColors.CreamSurface)
                .border(
                    width = 3.dp,
                    color = AppColors.Orange500,
                    shape = MaterialTheme.shapes.extraLarge
                )


        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                ,
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if(state.isEditingShoppingListTitle &&
                    state.selectedShoppingList == shoppingListUi) {

                    TextField(
                        modifier = Modifier
                            .padding(start = 26.dp,top = 26.dp)
                            .fillMaxWidth(0.7f)
                            .focusRequester(focusRequester)
                            .onFocusChanged {
                                if(
                                    !it.isFocused &&
                                    newShoppingListName != "" &&
                                    newShoppingListName != shoppingListUi.name
                                ) {
                                    println("SetShoppingListName $newShoppingListName")
                                    println("on ${state.selectedShoppingList}")
                                    textValidation = newShoppingListName
                                    onEvent(
                                        HomeEvent
                                            .SetShoppingListName(
                                                state.selectedShoppingList,
                                                newShoppingListName
                                            )
                                    )

                                    onEvent(
                                        HomeEvent
                                            .EditShoppingListTitle(false)
                                    )
                                } else {
                                    newShoppingListName = shoppingListUi.name
                                    if(
                                        !it.isFocused && (
                                                newShoppingListName == "" || (
                                                        newShoppingListName == shoppingListUi.name &&
                                                                textValidation != ""
                                                        )
                                                )
                                    ) {
                                        println("newShoppingListName: $newShoppingListName")
                                        Toast.makeText(
                                            context,
                                            "O nome da lista não foi alterado",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                                }
                            },
                        value = newShoppingListName,
                        placeholder = {
                            Text(text = "Digite o nome da Lista")
                        },
                        onValueChange = {
                            if (it.length <= 25) {
                                newShoppingListName = it
                                textValidation = "Validated"
                            }
                        },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            showKeyboardOnFocus = true,
                            capitalization = KeyboardCapitalization.Unspecified,
                            keyboardType = KeyboardType.Ascii,
                            imeAction = ImeAction.Done
                        ),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = AppColors.Transparent,
                            unfocusedContainerColor = if(textValidation != "")
                                AppColors.RedErrorBackground else AppColors.Transparent,
                            disabledContainerColor = AppColors.Transparent
                        ),
                        keyboardActions = KeyboardActions {
                            println("done")
                            focusManager.clearFocus()
                        }

                    )
                    LaunchedEffect(Unit) {
                        focusRequester.requestFocus()
                    }

                } else {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(0.73f),

                        ){
                        Text(
                            modifier = Modifier
                                .weight(.9f)
                                .padding(start = 26.dp)
                                .clickable(
                                    onClick = {
                                        onEvent(
                                            HomeEvent
                                                .SelectShoppingList(
                                                    shoppingListUi
                                                )
                                        )
                                        onEvent(
                                            HomeEvent
                                                .EditShoppingListTitle(
                                                    true
                                                )
                                        )
                                    }
                                ),
                            text = shoppingListUi.name,
                            color = AppColors.Black,
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.ExtraBold
                            ),
                            fontSize = 28.sp,
                        )
                        Icon(
                            modifier = Modifier
                                .size(20.dp),
                            imageVector = Icons.Filled.Edit,
                            contentDescription = "Edit name",
                            tint = AppColors.Orange500,

                            )
                    }
                }
                ButtonCustomizable(
                    modifier = Modifier
                        .padding(top = 26.dp)
                    ,
                    Icons.Default.Delete,
                    iconSize = 26.dp,
                    text = "",
                    contentDescription = "Remove the list",
                    onClick = {
                        onEvent(HomeEvent.DeleteShoppingList(shoppingListUi))
                    }
                )
            }

            shoppingListUi.shoppingItems.forEach { item ->
                Column (
                    modifier = Modifier
                        .padding(horizontal = 26.dp)
                        .focusRequester(focusRequester)


                ){
                    println(state.newItem)
                    if(item.idShoppingItem == state.newItem.idShoppingItem
                        && state.isEditShoppingItem) {
                        ListEditItem(item, state, onEvent)
                    } else {

                            ListShoppingItem(item, state, onEvent)

                    }
                }
            }

            // New Item
            if(shoppingListUi.idShoppingList == state.newItem.idShoppingList
                && state.newItem.idShoppingItem == null
                && state.isEditShoppingItem)
                ListEditItem(state.newItem, state, onEvent)


            Row (
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp)
            ){
                ButtonCustomizable(
                    modifier = Modifier,
                    Icons.Default.AddCircle,
                    iconSize = 24.dp,
                    text = "Add an item to the list",
                    contentDescription = "Add an item to the list",
                    onClick = {
                        println("onEvent(HomeEvent.AddShoppingItem)")
                        println("shoppingListUi.idShoppingList ${shoppingListUi.idShoppingList}")
                        onEvent(HomeEvent
                            .AddShoppingItem(
                                shoppingListUi.idShoppingList?:-1
                            )
                        )
                    }
                )
            }
        }
    }
}

@Composable
fun ListShoppingItem(
    item: ShoppingItemUi,
    state: HomeState,
    onEvent: (HomeEvent) -> Unit
){
    val dismissState = rememberSwipeToDismissBoxState(
        confirmValueChange = {
            if(it == SwipeToDismissBoxValue.StartToEnd) {
                // TODO validation()
                onEvent(HomeEvent.DeleteShoppingItem(item))
            }
            it != SwipeToDismissBoxValue.StartToEnd
        }
    )

    SwipeToDismissBox(
        modifier = Modifier
            .clip(MaterialTheme.shapes.extraSmall)
            .fillMaxWidth()
            .background(
                lerp(
                    AppColors.Red500,
                    AppColors.Transparent,
                    0f
                    //dismissState.progress
                )
            )
        ,
        enableDismissFromEndToStart = false,
        state = dismissState,
        backgroundContent = {
            if(dismissState.dismissDirection == SwipeToDismissBoxValue.StartToEnd) {
                Icon(
                    modifier = Modifier
                        .wrapContentSize(align = Alignment.BottomStart)
                        .fillMaxHeight()
                    ,
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Delete",
                    tint = AppColors.White
                )
            }
        }
    ) {
        Box(
            modifier = Modifier
                .background(AppColors.CreamSurface)
                .drawWithContent {
                    val strokeWidth = 1.dp.toPx()
                    val y = size.height - strokeWidth / 2

                    drawContent()

                    drawLine(
                        color = AppColors.Gray,
                        start = Offset(0f,y),
                        end = Offset(size.width,y),
                        strokeWidth = strokeWidth
                    )
                }
            ,

        ){
            Row (
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
            ) {
                Text(
                    modifier = Modifier
                        .weight(1f)
                        .clickable(
                            onClick = {
                                println("onEvent(HomeEvent.EditShoppingItem(item))")
                                onEvent(HomeEvent.EditShoppingItem(item))
                            }
                        ),
                    text = item.name,
                    color = AppColors.Black,
                    style = MaterialTheme.typography.bodySmall,
                )

                Text(
                    text = "${item.quantity} ${item.unity}",
                    color = AppColors.Black,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(end = 26.dp)
                )

                Checkbox(
                    checked = item.isChecked,
                    onCheckedChange = {
                        onEvent(HomeEvent.MarkShoppingItem(item.copy(isChecked = it)))
                    },
                    colors = CheckboxDefaults.colors(
                        checkedColor = AppColors.Orange500,
                        uncheckedColor = AppColors.Black
                    ),
                    modifier = Modifier.padding(end = 5.dp)
                )
            }
        }
    }
}

@Composable
fun ListEditItem(
    editItem: ShoppingItemUi,
    state: HomeState,
    onEvent: (HomeEvent) -> Unit
){
    val focusManager = LocalFocusManager.current
    val focusRequester = remember { FocusRequester() }

    Column(
        modifier = Modifier
            .background(
                AppColors.Orange500.copy(alpha = 0.1f),
                MaterialTheme.shapes.extraLarge,

                )
            .padding(horizontal = 26.dp)
            .drawBehind {
                val strokeWidth = 1.dp.toPx()
                val y = size.height - strokeWidth / 2
                drawLine(
                    color = AppColors.Gray,
                    start = Offset(0f,y),
                    end = Offset(size.width,y),
                    strokeWidth = strokeWidth
                )
            },

        ){
        Row (
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
        ){
            // ShoppingItem Name
            ItemTextField(
                modifier = Modifier
                    .weight(.7f)
                    .focusRequester(
                        focusRequester = focusRequester
                    )
                ,
                onEvent = onEvent,
                inputText = editItem.name,
                shoppingItemField = ShoppingItemField.NAME,
                KeyboardActions {
                    focusManager.moveFocus(focusDirection = FocusDirection.Right)
                },
                imeAction = ImeAction.Next
            )

            LaunchedEffect(Unit) {
                focusRequester.requestFocus()
            }

            // ShoppingItem Quantity
            ItemTextField(
                modifier = Modifier
                    .weight(.15f)
                ,
                onEvent = onEvent,
                inputText = editItem.quantity.toString(),
                shoppingItemField = ShoppingItemField.QUANTITY,
                KeyboardActions {
                    focusManager.moveFocus(focusDirection = FocusDirection.Right)
                },
                imeAction = ImeAction.Next
            )

            // ShoppingItem Unity
            ItemTextField(
                modifier = Modifier
                    .weight(.15f)
                ,
                onEvent = onEvent,
                inputText = editItem.unity,
                shoppingItemField = ShoppingItemField.UNITY,
                KeyboardActions {
                    focusManager.clearFocus()
                    onEvent(
                        HomeEvent
                            .AddShoppingItem(
                                state.newItem.idShoppingList,
                                state.newItem
                            )
                    )
                },
                imeAction = ImeAction.Done
            )

            Checkbox(
                checked = editItem.isChecked,
                onCheckedChange = {  },
                colors = CheckboxDefaults.colors(
                    checkedColor = AppColors.Orange500,
                    uncheckedColor = AppColors.Black
                ),
                modifier = Modifier
                    .padding(end = 5.dp)
                ,
                enabled = false
            )
        }
    }
}


@Composable
fun ItemTextField(
    modifier: Modifier,
    onEvent: (HomeEvent) -> Unit,
    inputText: String,
    shoppingItemField: ShoppingItemField,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    imeAction: ImeAction
){
    var text by remember {
        mutableStateOf(TextFieldValue(inputText))
    }

    BasicTextField(
        modifier = modifier
            .onFocusChanged {
                if(it.isFocused) {
                    text = text.copy(
                        selection = TextRange(0, text.text.length)
                    )
                }

                if(
                    !it.isFocused
                    && text.text != ""
                ) {
                    when (shoppingItemField) {
                        ShoppingItemField.NAME ->
                            onEvent(HomeEvent
                                .SetShoppingItemName(
                                    text.text
                                )
                            )

                        ShoppingItemField.QUANTITY ->
                            if(text.text.toIntOrNull() != null)
                                onEvent(HomeEvent
                                    .SetShoppingItemQuantity(
                                        text.text.toInt()
                                    )
                                )

                        ShoppingItemField.UNITY -> {
                            println("ShoppingItemField.UNITY")
                            onEvent(
                                HomeEvent
                                    .SetShoppingItemUnity(
                                        text.text
                                    )
                            )
                        }
                    }
                } else {
                   // .....
                }
            }

        ,
        value = text,
        onValueChange = {
            if (it.text.length <= 25) text = it
        },
        textStyle = MaterialTheme.typography.bodySmall.copy(color = AppColors.Black),
        singleLine = true,
        cursorBrush = SolidColor(AppColors.Black),
        decorationBox = { innerTextField ->
            if (text.text.isEmpty()) {
                Text(
                    text = "...",
                    style = MaterialTheme.typography.bodySmall,
                    color = AppColors.Gray
                )
            }
            innerTextField()
        },
        keyboardOptions = KeyboardOptions(
            showKeyboardOnFocus = true,
            capitalization = KeyboardCapitalization.Unspecified,
            keyboardType = KeyboardType.Ascii,
            imeAction = imeAction
        ),
        keyboardActions = keyboardActions
    )
}

@Preview(
    backgroundColor = 0xFFFDF5E6,
    showBackground = true,
    showSystemUi = true
)
@Composable
fun ListItemCardPreview() {
    val shoppingItems: List<ShoppingItemUi> = List(7) {
        ShoppingItemUi(
            idShoppingItem = it,
            name = "Item",
            quantity = 2,
            unity = "unity",
            isChecked = it % 2 == 0,
            idShoppingList = 1
        )
    }
    ListItemCard(
        ShoppingListUi(
            idShoppingList = 1,
            name = "Preview extended in two rows",
            shoppingItems = shoppingItems,
            idCategory = null
        ),
        modifier = Modifier,
        HomeState(),
        {}
    )
}


@Preview(
    backgroundColor = 0xFFFDF5E6,
    showBackground = true,
    showSystemUi = true
)
@Composable
fun EditingListNamePreview() {
    val shoppingItems: List<ShoppingItemUi> = List(6) {
        ShoppingItemUi(
            idShoppingItem = it,
            name = "Item",
            quantity = 2,
            unity = "unity",
            isChecked = it % 2 == 0,
            idShoppingList = 1
        )
    }
    val shoppingListUi = ShoppingListUi(
        idShoppingList = 1,
        name = "Preview",
        shoppingItems = shoppingItems,
        idCategory = null
    )

    ListItemCard(
        shoppingListUi,
        modifier = Modifier,
        HomeState(
            selectedShoppingList = shoppingListUi,
            isEditingShoppingListTitle = true
        ),
        onEvent = {}
    )
}

@Preview(
    backgroundColor = 0xFFFDF5E6,
    showBackground = true,
    showSystemUi = true
)
@Composable
fun EditingItemPreview() {
    val shoppingItems: List<ShoppingItemUi> = List(7) {
        ShoppingItemUi(
            idShoppingItem = it,
            name = "Item",
            quantity = 2,
            unity = "unity",
            isChecked = it % 2 == 0,
            idShoppingList = 1
        )
    }
    val shoppingListUi = ShoppingListUi(
        idShoppingList = 1,
        name = "Preview",
        shoppingItems = shoppingItems,
        idCategory = null
    )

    ListItemCard(
        shoppingListUi,
        modifier = Modifier,
        HomeState(
            selectedShoppingList = shoppingListUi,
            newItem = shoppingItems[5]
        ),
        onEvent = {}
    )
}
