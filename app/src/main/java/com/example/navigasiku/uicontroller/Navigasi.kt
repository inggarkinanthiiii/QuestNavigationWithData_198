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
}