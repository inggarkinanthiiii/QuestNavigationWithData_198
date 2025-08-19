package com.example.navigasiku.uicontroller

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.navigasiku.model.DataJK.jenisK
import com.example.navigasiku.view.FormIsian
import com.example.navigasiku.view.TampilData
import com.example.navigasiku.view.viewmodel.SiswaViewModel // Pastikan import ini ada

enum class Navigasi {
    Formulir,
    Detail
}

@Composable
fun DataApp(
    viewModel: SiswaViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
){
    Scaffold { isiRuang ->
        val uiState = viewModel.statusUI.collectAsState()
        NavHost(
            navController = navController,
            startDestination = Navigasi.Formulir.name,
            modifier = Modifier.padding(isiRuang)
        ) {
            composable(route = Navigasi.Formulir.name) {
                // PERBAIKAN: Gunakan .current untuk mendapatkan Context
                val konteks = LocalContext.current
                FormIsian (
                    pilihanJK = jenisK.map { id -> konteks.resources.getString(id) },
                    OnSubmitBtnClick = {
                        viewModel.setSiswa(it)
                        navController.navigate(Navigasi.Detail.name)
                    }
                )
            }
            composable(route = Navigasi.Detail.name) {
                TampilData (
                    statusUiSiswa = uiState.value,
                    onBackButtonClick = { cancelAndBackToFormulir(navController) }
                )
            }
        }
    }
}

private fun cancelAndBackToFormulir(
    navController: NavHostController
){
    navController.popBackStack(Navigasi.Formulir.name, inclusive = false)
}