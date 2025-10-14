package com.example.limonado

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.limonado.ui.theme.LimonadoTheme
import kotlin.random.Random
import androidx.compose.ui.unit.dp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LimonadoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LemonApp(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun LemonApp(modifier: Modifier = Modifier) {

    var step by remember { mutableStateOf(1) }
    var click by remember { mutableStateOf(0) }


    val imageRes = when (step) {
        1 -> R.drawable.lemon_tree
        2 -> R.drawable.lemon_squeeze
        3 -> R.drawable.lemon_drink
        else -> R.drawable.lemon_restart
    }


    val textRes = when (step) {
        1 -> R.string.pantalla1
        2 -> R.string.pantalla2
        3 -> R.string.pantalla3
        else -> R.string.pantalla4
    }


    Column(
        modifier = modifier
            .fillMaxSize()
            .wrapContentSize(Alignment.Center),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(imageRes),
            contentDescription = stringResource(textRes),
            modifier = Modifier.clickable {
                when(step){
                    1->{
                        step=2
                        click=Random.nextInt(2,5)
                    }
                    2->{
                        click-=1
                        if (click<=0){
                            step=3
                        }
                    }
                    3-> step=4
                    4->step=1

                }
            }
        )
        Text(text = stringResource(textRes),
            modifier= Modifier.padding(top = 16.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun LemonAppPreview() {
    LimonadoTheme {
        LemonApp()
    }
}
