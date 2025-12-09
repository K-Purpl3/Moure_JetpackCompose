package com.example.moure_jetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.moure_jetpackcompose.ui.theme.Moure_JetpackComposeTheme

private val messages: List<MyMessage> = listOf(
    MyMessage("title", "body"),
    MyMessage("title", "body"),
    MyMessage("title", "body"),
    MyMessage("title", "body"),
    MyMessage("title", "body"),
    MyMessage("title", "body"),
    MyMessage("title", "body"),
    MyMessage("title", "body"),
    MyMessage("title", "body"),
    MyMessage("title", "body"),
    MyMessage("title", "body"),
    MyMessage("title", "body"),
    MyMessage("title", "body"),
    MyMessage("title", "body"),
    MyMessage("title", "body"),
    MyMessage("title", "body"),
    MyMessage("title", "body"),
    MyMessage("title", "body"),
    MyMessage("title", "body"),
    MyMessage("title", "body"),
    MyMessage("title", "body"),
    MyMessage("title", "body"),

    )

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Column {
                //Text(text = "Hola TEXT")
                //MyComponent()
                //PreviewComponent()
                MyMessages(messages)
            }
        }
    }
}


data class MyMessage (val title: String, val body: String)

@Composable
fun MyMessages(messages: List<MyMessage>) {
    LazyColumn {
        items(messages) { message ->
            MyComponent(message)
        }
    }
}

@Composable
fun MyComponent(message: MyMessage) {
    Row(modifier = Modifier.padding(8.dp)) {
        MyImage()
        MyTexts(message)
    }
}

@Composable
fun MyTexts(message: MyMessage) {
    Column(
        modifier = Modifier
            .padding(start = 12.dp, top = 4.dp) //padding aquí
    ) {
        MyText(
            text = message.title,
            body = message.body
        )
    }
}

@Composable
fun MyText(text: String, body: String) {
    Column {
        Text(text)
        Text(body)
    }
}


@Composable
fun MyImage(){
    Image(
        painterResource(R.drawable.noelle),
        "content Descritpion",
        modifier = Modifier.size(80.dp).
                    clip(CircleShape).
                    background(Color.Transparent).
                    size(64.dp).
                    padding(1.dp)
    //null tambien sirve
    )
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Moure_JetpackComposeTheme {
        Greeting("Android")
    }
}