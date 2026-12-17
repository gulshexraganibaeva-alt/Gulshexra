package com.example.gulshexra

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import coil3.compose.AsyncImage
import kotlinx.serialization.Serializable

@Serializable
object First


@Serializable
data class Second(val name: String)

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(
        navController = navController, startDestination = First
    ) {
        composable<First> {
            FirstPage(navController = navController)
        }
        composable<Second> { backEntry ->
            val name = backEntry.toRoute<Second>().name
            SecondPage(navController = navController, name = name)
        }

    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun FirstPage(navController: NavController) {
    Scaffold() { innerPadding ->
        LazyColumn(Modifier.padding(innerPadding)) {
            stickyHeader {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .height(60.dp)
                        .background(Color.Gray)
                )
            }
            items(items = personList) {
                PersonCard(it, onCardClicked = {
                    navController.run { navigate(Second(name = )) }
                })
            }
        }

    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SecondPage(navController: NavController, name: String) {
    Scaffold(floatingActionButton = {
        FloatingActionButton(onClick = {}) {
            Icon(Icons.Default.Add, contentDescription = null)
        }
    }, topBar = {
        TopAppBar(title = { Text(name) }, navigationIcon = {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.Default.ArrowBack, contentDescription = null)
            }
        })
    }) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
        ) { }
    }
}
@Composable
fun PersonCard(person: PersonModel, onCardClicked:()-> Unit) {
    Card(
        modifier = Modifier
            .fillMaxSize()
            .padding(vertical = 5.dp, horizontal = 5.dp), colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Row(
            modifier = Modifier
                .padding(10.dp)
                .clickable() {
                   onCardClicked
                }) {
            AsyncImage(
                person.image, contentDescription = null,
                modifier = Modifier
                    .clip(CircleShape)
                    .padding(end = 10.dp)
            )
            Text(person.name)
        }
    }
}

