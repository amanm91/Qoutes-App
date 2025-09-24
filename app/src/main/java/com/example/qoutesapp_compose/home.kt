package com.example.qoutesapp_compose

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.composable

@Composable
fun homeScreen(navController: NavController) {

    Column(modifier = Modifier.padding(top = 40.dp)) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp, 10.dp, 10.dp, 20.dp)
                .fillMaxHeight(0.15f),
            shape = RoundedCornerShape(20.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                Color(0xCDF47F0A),
                                Color(0xFFE08F75),
                                Color(0xFF6A6766)
                            )
                        )
                    )
                    .padding(10.dp)
                    .clickable {
                        navController.navigate("favourites")
                    }
            ) {
                Text(
                    text = "Favourites",
                    style = MaterialTheme.typography.displayMedium,
                    color = Color.White,
                )
            }
        }

        Column(
            modifier = Modifier
                .padding(10.dp)
                .fillMaxHeight(0.95f),
            verticalArrangement = Arrangement.SpaceEvenly
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(0.dp, 1.dp, 0.dp, 2.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .padding(5.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .clickable {
                            val category = "motivational"

                            navController.navigate("motivationalqoutes/$category")
                        },
                    contentAlignment = Alignment.Center,
                ) {
                    image(
                        R.drawable.motivational, "MOTIVATIONAL"
                    )
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .padding(5.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .clickable {
                            val category="success"
                            navController.navigate("success/$category")
                        },
                    contentAlignment = Alignment.Center,
                ) {
                    image(R.drawable.leadership, "SUCCESS")
                }
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(0.dp, 2.dp, 0.dp, 2.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .padding(5.dp)
                        .clickable {
                            val category="selfbelive"
                            navController.navigate("selfbelive/$category")
                        }
                        .clip(RoundedCornerShape(20.dp)),
                    contentAlignment = Alignment.Center,

                    ) {
                    image(R.drawable.selfbelief, "SELF BELIEF")
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .padding(5.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .clickable {
                            val category="gratitude"
                            navController.navigate("gratitude/$category")
                        },
                    contentAlignment = Alignment.Center,
                ) { image(R.drawable.gratitude, "GRATITUDE") }
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(0.dp, 2.dp, 0.dp, 2.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.5f)
                        .fillMaxHeight()
                        .padding(5.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .clickable{
                            val category = "love"
                            navController.navigate("loveQoutes/$category")
                        },
                    contentAlignment = Alignment.Center,
                    ) { image(R.drawable.love, "LOVE") }
                Box(
                    modifier = Modifier
                        .padding(5.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .clickable {
                            val category="friend"
                            navController.navigate("friend/$category")
                        },
                    contentAlignment = Alignment.Center,
                ) { image(R.drawable.friend, "FRIEND") }
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(0.dp, 2.dp, 0.dp, 2.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.5f)
                        .fillMaxHeight()
                        .padding(5.dp)
                        .clip(RoundedCornerShape(20.dp)).clickable {
                            val category="funny"
                            navController.navigate("funny/$category")
                        },
                    contentAlignment = Alignment.Center,

                    ) { image(R.drawable.funny, "FUNNY") }
                Box(
                    modifier = Modifier
                        .padding(5.dp)
                        .clip(RoundedCornerShape(20.dp)).clickable {
                            val category="birthday"
                            navController.navigate("birthday/$category")
                        },
                    contentAlignment = Alignment.Center,
                ) { image(R.drawable.birthday, "BIRTHDAY") }
            }
        }
    }

}

@Composable
fun image(imageid: Int, type: String) {
    Image(
        painter = painterResource(id = imageid),
        contentDescription = null,
        contentScale = ContentScale.Crop,
        modifier = Modifier.fillMaxSize(),

        )
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color.Transparent,
                        Color(0xCC000000) // semi-transparent black
                    )
                )
            )
    )
    Text(
        text = type,
        style = MaterialTheme.typography.titleMedium,
        color = Color.White,
        fontSize = 19.sp,
        fontWeight = FontWeight.Bold
    )
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun navigationGraph() {
    val context = LocalContext.current
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "homeScreen"){
        composable("homeScreen") {
            homeScreen(navController)
        }
        composable("favourites") {
//            val quoteList = loadQoutes(context)

//            FavoritesScreen(allQuotes =quoteList)

            FavoritesScreen()
        }
        composable("motivationalqoutes/{category}") { backStackEntry ->
            val category = backStackEntry.arguments?.getString("category") ?: ""
            showQoutes(category = category)
        }
        composable("success/{category}"){
            backstackEntry ->
            val category=backstackEntry.arguments?.getString("category")?: ""
            showQoutes(category)
        }
        composable("selfbelive/{category}"){
                backstackEntry ->
            val category=backstackEntry.arguments?.getString("category")?: ""
            showQoutes(category)
        }
        composable("gratitude/{category}"){
                backstackEntry ->
            val category=backstackEntry.arguments?.getString("category")?: ""
            showQoutes(category)
        }
        composable("friend/{category}"){
                backstackEntry ->
            val category=backstackEntry.arguments?.getString("category")?: ""
            showQoutes(category)
        }
        composable("funny/{category}"){
                backstackEntry ->
            val category=backstackEntry.arguments?.getString("category")?: ""
            showQoutes(category)
        }
        composable("birthday/{category}"){
                backstackEntry ->
            val category=backstackEntry.arguments?.getString("category")?: ""
            showQoutes(category)
        }
        composable("loveQoutes/{category}"){
            backstackEntry ->
            val category = backstackEntry.arguments?.getString("category") ?: ""
            showQoutes(category = category)
        }

    }
}


