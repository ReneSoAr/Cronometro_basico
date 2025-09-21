package com.example.cronometrobasico.views

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.cronometrobasico.components.CronoCard
import com.example.cronometrobasico.components.FloatingButton
import com.example.cronometrobasico.components.MainTitle
import com.example.cronometrobasico.components.formatTiempo
import com.example.cronometrobasico.viewModels.CronosViewModel
import me.saket.swipe.SwipeAction
import me.saket.swipe.SwipeableActionsBox

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeView(navController: NavController, cronosViewModel: CronosViewModel) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { MainTitle(title = "Crono App") },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            )
        },

        floatingActionButton = {
            FloatingButton()
            {
                navController.navigate("AddView")
            }
        }

    ) {
        ContentHomeView(it, navController, cronosViewModel)
    }
}

@Composable
fun ContentHomeView(
    it: PaddingValues,
    navController: NavController,
    cronosViewModel: CronosViewModel
) {
    Column(
        modifier = Modifier
            .padding(it)
    ) {
        val cronosList by cronosViewModel.cronosList.collectAsState()
        LazyColumn {
            items(cronosList) { item ->
                val delete = SwipeAction(
                    icon = rememberVectorPainter(Icons.Default.Delete),
                    background = Color.Red,
                    onSwipe = {cronosViewModel.deleteCrono(item)}
                )
                SwipeableActionsBox(endActions = listOf(delete), swipeThreshold = 130.dp) {
                    CronoCard(titulo = item.title, crono = formatTiempo(item.crono)) {
                        navController.navigate("EditView/${item.id}")
                    }
                }

            }
        }

    }
}