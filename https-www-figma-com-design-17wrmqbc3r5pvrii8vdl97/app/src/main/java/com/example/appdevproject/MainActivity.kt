package com.example.appdevproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.appdevproject.ui.AppDevProjectApp
import com.example.appdevproject.ui.AppDevTheme
import com.example.appdevproject.ui.ProjectViewModel
import com.example.appdevproject.ui.ProjectViewModelFactory

class MainActivity : ComponentActivity() {
    private val viewModel: ProjectViewModel by viewModels {
        ProjectViewModelFactory((application as AppDevApplication).repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppDevTheme {
                AppDevProjectApp(viewModel = viewModel)
            }
        }
    }
}
