package com.hira.kidas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.hira.kidas.ui.theme.Hira
import com.hira.kidas.ui.theme.HiraTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HiraTheme {
                ThemeCheck()
            }
        }
    }
}

/** Écran provisoire : vérifie logo, couleurs et typo. Remplacé à l'étape 3. */
@androidx.compose.runtime.Composable
private fun ThemeCheck() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Hira.colors.bg),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Box(
                modifier = Modifier
                    .size(112.dp)
                    .clip(RoundedCornerShape(26.dp))
                    .background(Hira.colors.blue),
                contentAlignment = Alignment.Center,
            ) {
                Image(
                    painter = painterResource(R.drawable.ic_bird),
                    contentDescription = null,
                    modifier = Modifier.size(66.dp),
                )
            }
            Spacer(Modifier.height(20.dp))
            Text(text = "Hira", style = Hira.type.title, color = Hira.colors.t1)
            Spacer(Modifier.height(4.dp))
            Text(text = "v0.1.0", style = Hira.type.caption, color = Hira.colors.t2)
        }
    }
}
