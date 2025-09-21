package com.example.cronometrobasico.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.cronometrobasico.R
import com.example.cronometrobasico.components.CircleButton
import com.example.cronometrobasico.components.MainIconButton
import com.example.cronometrobasico.components.MainTextField
import com.example.cronometrobasico.components.MainTitle
import com.example.cronometrobasico.components.formatTiempo
import com.example.cronometrobasico.model.CronoModel
import com.example.cronometrobasico.viewModels.CronometroViewModel
import com.example.cronometrobasico.viewModels.CronosViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditView(
    navController: NavController,
    cronometroViewModel: CronometroViewModel,
    cronosViewModel: CronosViewModel,
    id: Long
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { MainTitle(title = "Add Crono") },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                ),
                navigationIcon = {
                    MainIconButton(
                        icon = Icons.AutoMirrored.Default.ArrowBack
                    ) { navController.popBackStack() }
                }
            )
        },

        ) {
        ContentEditView(it, cronometroViewModel, cronosViewModel, navController, id)
    }
}

@Composable
fun ContentEditView(
    it: PaddingValues,
    cronometroViewModel: CronometroViewModel,
    cronosViewModel: CronosViewModel,
    navController: NavController,
    id: Long
) {

    val state = cronometroViewModel.state

    LaunchedEffect(state.cronometroActivo) {
        cronometroViewModel.cronos()
    }

    LaunchedEffect(Unit) {
        cronometroViewModel.getCronoById(id = id)
    }

    Column(
        modifier = Modifier
            .padding(it)
            .padding(top = 30.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = formatTiempo(cronometroViewModel.tiempo),
            fontSize = 50.sp,
            fontWeight = FontWeight.Bold
        )

        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.padding(vertical = 16.dp)
        ) {

            //Iniciar
            CircleButton(
                icon = painterResource(id = R.drawable.play),
                enabled = !state.cronometroActivo
            )
            {
                cronometroViewModel.iniciar()
            }

            //Pausar

            CircleButton(
                icon = painterResource(id = R.drawable.pausa),
                enabled = state.cronometroActivo
            )
            {
                cronometroViewModel.pausar()
            }

        }

        MainTextField(
            value = state.title,
            onValueChange = { cronometroViewModel.onValue(it) },
            label = "Title"
        )

        Button(
            onClick = {
                cronosViewModel.updateCrono(
                    CronoModel(
                        id = id,
                        title = state.title,
                        crono = cronometroViewModel.tiempo
                    )
                )


                navController.popBackStack()

            }
        ) {
            Text(text = "Guardar")
        }
        DisposableEffect(Unit){
            onDispose {
                cronometroViewModel.detener()
            }
        }

    }
}


