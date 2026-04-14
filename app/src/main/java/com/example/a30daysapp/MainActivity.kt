package com.example.a30daysapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.a30daysapp.model.DaysRepository
import com.example.a30daysapp.ui.theme.A30DaysAppTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            A30DaysAppTheme {
                DaysApp()
            }
        }
    }
}

@Composable
fun DaysApp() {
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .padding(dimensionResource(R.dimen.padding_medium))
    ) { innerPadding ->
        val days = DaysRepository.days
        DaysDisplayed(days, innerPadding)
    }
}

@Preview(showBackground = true)
@Composable
fun DaysAppPreview() {
    A30DaysAppTheme{
        DaysApp()
    }
}