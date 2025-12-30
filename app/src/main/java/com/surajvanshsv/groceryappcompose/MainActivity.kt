package com.surajvanshsv.groceryappcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.surajvanshsv.groceryappcompose.ui.theme.GroceryAppComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GroceryAppComposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MyCustomLazyColumn(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun MyCustomLazyColumn(modifier: Modifier = Modifier){
    // data source
    val groupedItem = mapOf(
        "Fruits" to listOf(
            Item("Apple", "A sweet red Fruit",R.drawable.apple),
            Item("Banana", "A long yellow Fruit",R.drawable.bananas),
            Item("Cherry","A small red Fruit",R.drawable.cherry),
            Item("Mango","A delicious Fruit",R.drawable.mango),
            Item("WaterMelon","A big and sweet Fruit", R.drawable.watermelon),
            Item("Grapes", "Tasty fruits", R.drawable.grapes)
        ),

        "Vegetables" to listOf(
            Item("Carrot", "A long orange vegetable",R.drawable.carrot),
            Item("Lettuce","A leafy green vegetable",R.drawable.lettuce),
            Item("Broccoli","A beautiful vegetable",R.drawable.brocoli),
            Item("Onion", "Amazing Vegetable", R.drawable.onion),
            Item("Potato","A yellow vegetable",R.drawable.potato),
            Item("Tomato","A red and sweet vegetable",R.drawable.tomato),
            Item("Pea", "Sweet Vegetable",R.drawable.pea)
        )
    )


    LazyColumn(modifier) {
        groupedItem.forEach {
            (header,items) -> stickyHeader {
                MyCustomHeader(header)
        }
            items(items) {
                item -> MyCustomCards(item)
            }
        }
    }



}

@Composable
fun MyCustomCards(item: Item) {
    Card(modifier = Modifier.padding(8.dp)
        .fillMaxWidth(),
        shape = RoundedCornerShape(4.dp),
        elevation = CardDefaults.cardElevation(5.dp)
    ) {

        Column(modifier = Modifier.padding(8.dp)
            .fillMaxWidth()
        ) {
            Image(
                painter = painterResource(item.img),
                contentDescription = "image title",
                modifier = Modifier.fillMaxWidth()
                    .height(180.dp),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                item.title,
                modifier = Modifier.padding(start = 8.dp, top = 4.dp, end = 8.dp, bottom = 4.dp),
                fontSize = 24.sp
            )
            Spacer(Modifier.height(4.dp))

            Text(
                text = item.desc,
                fontSize = 18.sp,
                modifier = Modifier.padding(start = 8.dp, top = 1.dp, end = 8.dp, bottom = 4.dp),

                )
        }
    }
}


@Composable
fun MyCustomHeader(titleheader: String) {
    Text(
        text = titleheader,
        fontSize = 36.sp,
        modifier = Modifier
            .background(Color.Green)
            .fillMaxWidth()
            .padding(5.dp)
    )
}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    GroceryAppComposeTheme {
        Greeting("Android")
    }
}