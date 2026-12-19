package com.shaxsanem.shaxcom3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import coil3.compose.AsyncImage
import kotlinx.serialization.Serializable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppNavigation()
        }
    }
}

@Serializable
object First

@Serializable
data class Second(val name: String)

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(  //lokatsiyalardi basqaradi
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
@Composable
fun FirstPage(navController: NavController) {
    Scaffold { innerPadding ->
        LazyColumn(modifier = Modifier.padding(innerPadding)) {
            stickyHeader {
                Box(
                    modifier = Modifier.fillMaxWidth().height(60.dp).background(Color.DarkGray)
                )
            }
            items(items = personList) {
                PersonCard(it, navController)
            }
        }
    }
}

@Composable
fun PersonCard(person: Personmodel, navController: NavController) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(5.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.LightGray
        ),
        elevation = CardDefaults.cardElevation(10.dp)
    ) {
        Row(modifier = Modifier.padding(10.dp).padding(horizontal = 10.dp).clickable {
            navController.navigate(Second(name = person.name))
        }) {
            AsyncImage(
                person.image,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.width(55.dp).height(55.dp).shadow(25.dp).clip(CircleShape)
            )
            Spacer(modifier = Modifier.padding(10.dp))
            Text(person.name, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold)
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
                Icon(Icons.Default.Close, contentDescription = null)
            }
        }, actions = {
            Icon(Icons.Default.Share, contentDescription = null)
        })
    }) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
        ) {

        }
    }
}


