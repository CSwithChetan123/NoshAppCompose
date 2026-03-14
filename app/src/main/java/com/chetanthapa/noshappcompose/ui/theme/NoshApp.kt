package com.chetanthapa.noshappcompose.ui.theme

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.chetanthapa.noshappcompose.R
import com.chetanthapa.noshappcompose.viewmodel.HomeViewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import com.chetanthapa.noshappcompose.data.Dish
import kotlin.collections.filter


@Composable
fun NoshApp() {

    val viewModel: HomeViewModel = viewModel() // ✅ reuses same ViewModel
    val dishes = viewModel.dishes.collectAsState()

    var isDishSelected by remember { mutableStateOf(false) }
    var isIngredientSelected by remember { mutableStateOf(false) }
    var selectedCategory by remember { mutableStateOf("") }

    var searchText by remember { mutableStateOf("") }


    var dishCategory = listOf<Pair<String, String>>()
    var ingredientCategory = listOf<Pair<String, String>>()

    dishCategory = dishes.value.map { it.dishCategory to it.imageUrl }.distinct()
    ingredientCategory = dishes.value.map { it.ingredientCategory to it.imageUrl }.distinct()

    Row(
        modifier = Modifier
            .fillMaxSize()
            .padding(start = 8.dp, end = 8.dp, top = 30.dp, bottom = 8.dp)
    ) {
        Column(
            modifier = Modifier
                .width(80.dp)
                .padding(start = 8.dp)
        ) {
            Image(
                    painter = painterResource(id = R.drawable.img),
            contentDescription = "Home",
            modifier = Modifier
                .width(30.dp)
                .height(30.dp)
                .padding(start = 5.dp)
            )
            Text(text = "Home")
            Spacer(modifier = Modifier.height(10.dp))
            Image(
                painter = painterResource(id = R.drawable.img_1),
                contentDescription = "Reheat",
                modifier = Modifier
                    .width(30.dp)
                    .height(30.dp)
                    .padding(start = 5.dp)
            )
            Text(text = "Reheat")
            Spacer(modifier = Modifier.height(10.dp))
            Image(
                painter = painterResource(id = R.drawable.img_2),
                contentDescription = "Present",
                modifier = Modifier
                    .width(30.dp)
                    .height(30.dp)
                    .padding(start = 5.dp)
            )
            Text(text = "Preset")
            Spacer(modifier = Modifier.height(10.dp))
            Image(
                painter = painterResource(id = R.drawable.img_3),
                contentDescription = "Copilot",
                modifier = Modifier
                    .width(30.dp)
                    .height(30.dp)
                    .padding(start = 5.dp)
            )
            Text(text = "Copilot")
            Spacer(modifier = Modifier.height(10.dp))
            Image(
                painter = painterResource(id = R.drawable.img_4),
                contentDescription = "Flavour",
                modifier = Modifier
                    .width(30.dp)
                    .height(30.dp)
                    .padding(start = 5.dp)
            )
            Text(text = "Flavour")
            Spacer(modifier = Modifier.height(10.dp))
            Image(
                painter = painterResource(id = R.drawable.img_5),
                contentDescription = "Care Mode",
                modifier = Modifier
                    .width(30.dp)
                    .height(30.dp)
                    .padding(start = 5.dp)
            )
            Text(text = "Care Mode")
            Spacer(modifier = Modifier.height(10.dp))
            Image(
                painter = painterResource(id = R.drawable.img_6),
                contentDescription = "Support",
                modifier = Modifier
                    .width(30.dp)
                    .height(30.dp)
                    .padding(start = 5.dp)
            )
            Text(text = "Support")

        }

        // Main Content

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {

            // Search Box
            OutlinedTextField(
                value = searchText,
                onValueChange = {
                    searchText = it
                    if(it.isEmpty()){
                        selectedCategory = ""
                    }
                },
                label = { Text("\uD83D\uDD0D Look up dishes") },
                modifier = Modifier
                    .fillMaxWidth()

            )
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.Center

            ) {
                Text(
                    text = "Recommended",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.width(15.dp))
                Text(
                    text = "Favourites",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(10.dp))

            //1st Food Item
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 8.dp)
            ) {
                items(dishes.value.size){
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center

                    ) {
                            AsyncImage(
                                model = dishes.value[it].imageUrl,
                                contentDescription = "image",
                                modifier = Modifier
                                    .height(100.dp)
                                    .width(100.dp)

                            )
                            Spacer(modifier = Modifier.width(5.dp))
                            Text(text = "4.0")
                            Spacer(modifier = Modifier.height(5.dp))

                        Text(dishes.value[it].dishName)
                        Spacer(modifier = Modifier.height(5.dp))
                        Row(

                        ) {
                            Text("⏱ ${dishes.value[it].time}min")
                            Spacer(modifier = Modifier.width(5.dp))
                            Text("Easy")

                        }

                    }
                    Spacer(modifier = Modifier.width(15.dp))

                }
            }
            Spacer(modifier = Modifier.height(20.dp))
            Text(text = "Previously Cooked", fontSize = 15.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(10.dp))
            //2nd Food Item
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_9),
                    contentDescription = "Home",
                    modifier = Modifier
                        .height(50.dp)
                        .width(50.dp)
                )
                Spacer(modifier = Modifier.width(5.dp))
                Column() {
                    Text(text = "Avocado Toast")
                    Spacer(modifier = Modifier.height(5.dp))
                    Text(text = "Today. 4:33PM")
                    Spacer(modifier = Modifier.height(5.dp))
                    Text(text = "⭐4.5")
                }

                //next iteams
                Image(
                    painter = painterResource(id = R.drawable.img_10),
                    contentDescription = "Home",
                    modifier = Modifier
                        .height(50.dp)
                        .width(50.dp)
                )
                Spacer(modifier = Modifier.width(5.dp))
                Column() {
                    Text(text = "Avocado Toast")
                    Spacer(modifier = Modifier.height(5.dp))
                    Text(text = "Today. 4:33PM")
                    Spacer(modifier = Modifier.height(5.dp))
                    Text(text = "⭐4.5")
                }

                Image(
                    painter = painterResource(id = R.drawable.img_11),
                    contentDescription = "Home",
                    modifier = Modifier
                        .height(50.dp)
                        .width(50.dp)
                )
                Spacer(modifier = Modifier.width(5.dp))
                Column() {
                    Text(text = "Avocado Toast")
                    Spacer(modifier = Modifier.height(5.dp))
                    Text(text = "Today. 4:33PM")
                    Spacer(modifier = Modifier.height(5.dp))
                    Text(text = "⭐4.5")
                }

                Image(
                    painter = painterResource(id = R.drawable.img_12),
                    contentDescription = "Home",
                    modifier = Modifier
                        .height(50.dp)
                        .width(50.dp)
                )
                Spacer(modifier = Modifier.width(5.dp))
                Column() {
                    Text(text = "Avocado Toast")
                    Spacer(modifier = Modifier.height(5.dp))
                    Text(text = "Today. 4:33PM")
                    Spacer(modifier = Modifier.height(5.dp))
                    Text(text = "⭐4.5")
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically

            ) {

                Button(

                    onClick = {
                        isDishSelected = true
                        isIngredientSelected = false

                    },
                ){
                    Text(text = "Dish")

                }
                Spacer(modifier = Modifier.width(15.dp))
                Button(
                    onClick = {
                        isIngredientSelected = true
                        isDishSelected = false


                    },
                ){
                    Text(text = "Ingredients")

                }
            }

            //3rd Food Item (Logic), Categories and Ingredients
            if(isDishSelected){
                CategoryRow(dishCategory, onCategoryClicked = {
                    selectedCategory = it
                })
            }else{
                CategoryRow(ingredientCategory, onCategoryClicked = {
                    selectedCategory = it
                })
            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
            ){
                Text("⇅  Sort")
                Spacer(modifier = Modifier.width(8.dp))
                Text("↻  Previously Cooked")
                Spacer(modifier = Modifier.width(8.dp))
                Text("⚡  Quick Recipes")
                Spacer(modifier = Modifier.width(8.dp))
                Text("\uD83C\uDF7D  Cuisines")
                Spacer(modifier = Modifier.width(8.dp))
                Text("\uD83E\uDD57  Diet Type")
            }
            Spacer(modifier = Modifier.height(20.dp))

            //4th Food Item, Bottom food
            when{
                searchText.isEmpty() && selectedCategory.isEmpty() ->{
                    BottomRowFood(dishes.value)
                }
                searchText.isNotEmpty() ->{
                    val dishName = dishes.value.filter { it.dishName.contains(searchText, ignoreCase = true) }
                    val categoryName = dishes.value.filter { it.dishCategory.contains(searchText, ignoreCase = true) }
                    val ingredientName = dishes.value.filter { it.ingredientCategory.contains(searchText, ignoreCase = true) }
                    val filterDish = dishName + categoryName + ingredientName
                    BottomRowFood(filterDish.distinct())
                }
                isDishSelected ->{
                    if(selectedCategory.isEmpty()){
                        BottomRowFood(dishes.value)
                    }
                    else{
                        val filterDish = dishes.value.filter { it.dishCategory == selectedCategory }
                        BottomRowFood(filterDish)

                    }
                }
                isIngredientSelected ->{
                    if(selectedCategory.isEmpty()){
                        BottomRowFood(dishes.value)
                    }
                    else{
                        val filterDish = dishes.value.filter { it.ingredientCategory == selectedCategory }
                        BottomRowFood(filterDish)

                    }
                }
                else ->{
                    BottomRowFood(dishes.value)
                }
            }




        }
    }

    
}


@Composable
fun CategoryRow(
    category: List<Pair<String, String>>,
    onCategoryClicked: (String) -> Unit
) {
    val size = category.size
    LazyRow(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        items(size){

            Box(
                modifier = Modifier
                    .clickable {
                        onCategoryClicked(category[it].first)
                    }
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center

                ) {
                    AsyncImage(
                        model = category[it].second,
                        contentDescription = "image",
                        modifier = Modifier
                            .height(50.dp)
                            .width(50.dp)
                    )
                    Spacer(modifier = Modifier.height(5.dp))
                    Text(text = category[it].first)
                    Spacer(modifier = Modifier.height(10.dp))


                }

            }
            Spacer(modifier = Modifier.width(15.dp))





        }

    }


    
}

@Composable
fun BottomRowFood(dishes: List<Dish>) {
    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 8.dp)
    ) {
        items(dishes.size) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center

            ) {
                AsyncImage(
                    model = dishes[it].imageUrl,
                    contentDescription = "image",
                    modifier = Modifier
                        .height(100.dp)
                        .width(100.dp)

                )
                Spacer(modifier = Modifier.width(5.dp))
                Text(text = "4.0")
                Spacer(modifier = Modifier.height(5.dp))

                Text(dishes[it].dishName)
                Spacer(modifier = Modifier.height(5.dp))
                Row(

                ) {
                    Text("⏱ ${dishes[it].time}min")
                    Spacer(modifier = Modifier.width(5.dp))
                    Text("Easy")

                }

            }
            Spacer(modifier = Modifier.width(15.dp))

        }
    }


}