package com.example.quickernotes
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.quickernotes.ui.theme.QuickNotesAppTheme


@Composable
@Preview
fun App() {
  //start
    QuickNotesAppTheme{
        Scaffold {
            Column (modifier = Modifier.padding(it)){

            }
        }
    }



}