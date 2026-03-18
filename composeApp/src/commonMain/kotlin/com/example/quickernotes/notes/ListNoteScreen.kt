package com.example.quickernotes.notes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.quickernotes.model.Note

@Composable

fun ListNoteScreen(List: List<Note>){
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(List){
      NoteItem (note = it)
        }
    }
}

fun getramdomColor(): Color {
    return Color((155..255).random(),(155..255).random(),(155..255).random())
}

@Composable
fun NoteItem(note: Note){
    Box(
        modifier = Modifier.padding(8.dp).fillMaxWidth().padding(8.dp)
       .background(getramdomColor()).clip(RoundedCornerShape(30.dp))
    ) {
        Text(text = note.title, fontSize = 20.sp)
    }

}

@Composable
@Preview
fun perviewList(){
    ListNoteScreen(listOf(
        Note("this is the first notesdgfwsdfwsnbkdc hsgdbhcfghvfhbgcvbnsxscgshdcghad cas s dvsds", "Description")
               , Note("this is the first notesdgfwsdfwsnbkdc hsgdbhcfghvfhbgcvbnsxscgshdcghad cas s dvsds", "Description"),
        Note("this is the first notesdgfwsdfwsnbkdc hsgdbhcfghvfhbgcvbnsxscgshdcghad cas s dvsds", "Description"))
    )
}