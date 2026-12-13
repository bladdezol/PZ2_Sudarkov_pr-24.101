package com.sudarkov.pz2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sudarkov.pz2.ui.theme.SportTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { SportTheme { ImportedResourcesScreen() } }
    }
}

@Composable
fun ImportedResourcesScreen() {
    Column(Modifier.fillMaxSize().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Image(painterResource(R.drawable.sport_banner), contentDescription = "Баннер SportLife", modifier = Modifier.fillMaxWidth().height(190.dp))
        Spacer(Modifier.height(18.dp))
        Image(painterResource(R.mipmap.ic_logo), contentDescription = "Логотип", modifier = Modifier.size(80.dp))
        Text("SportLife", fontSize = 28.sp)
        Text("Импортированные ресурсы Figma", style = MaterialTheme.typography.titleMedium)
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            Image(painterResource(R.mipmap.ic_home), contentDescription = "Главная", modifier = Modifier.size(48.dp))
            Image(painterResource(R.mipmap.ic_dumbbell), contentDescription = "Тренировки", modifier = Modifier.size(48.dp))
            Image(painterResource(R.mipmap.ic_calendar), contentDescription = "Календарь", modifier = Modifier.size(48.dp))
        }
        Spacer(Modifier.height(12.dp))
        Image(painterResource(R.drawable.workout_card), contentDescription = "Карточка тренировки", modifier = Modifier.fillMaxWidth().height(150.dp))
    }
}
