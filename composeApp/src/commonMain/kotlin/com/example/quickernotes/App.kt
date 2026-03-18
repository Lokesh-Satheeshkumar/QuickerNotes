package com.example.quickernotes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.quickernotes.ui.theme.QuickNotesAppTheme
import org.jetbrains.compose.resources.painterResource
import quickernotes.composeapp.generated.resources.Res
import quickernotes.composeapp.generated.resources.compose_multiplatform
import quickernotes.composeapp.generated.resources.dummy


@Composable
@Preview
fun App() {
    //start
    QuickNotesAppTheme {
        Scaffold(
            floatingActionButton = {
                FloatingActionButton(onClick = {}, shape = CircleShape) {
                    Text(text = "+", fontSize = 18.sp)
                }
            }
        ) {
            Column(modifier = Modifier.padding(it)) {
                Text(text = "Notes", modifier = Modifier.fillMaxWidth().padding(20.dp), fontSize = 30.sp)

                EmptyView()
            }
        }
    }
}





@Composable
fun EmptyView() {
Box(modifier = Modifier .fillMaxSize()) {
    Column(modifier = Modifier.align ( Alignment.Center)){
        Image(painterResource(Res.drawable.dummy) , contentDescription = null, modifier = Modifier.size(400.dp).padding(30.dp))
Text(
    text = "No Notes Yet",
    modifier = Modifier.align(Alignment.CenterHorizontally),
    fontSize = 20.sp
)
    }
}

}

