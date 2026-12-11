package mg.aingana.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mg.aingana.app.ui.theme.AinganaBg
import mg.aingana.app.ui.theme.AinganaDarkText
import mg.aingana.app.ui.theme.AinganaLime
import mg.aingana.app.ui.theme.AinganaMuted
import mg.aingana.app.ui.theme.AinganaPanel
import mg.aingana.app.ui.theme.AinganaTheme
import mg.aingana.app.ui.theme.AinganaWhite

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AinganaTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = AinganaBg) {
                    HomeScreen()
                }
            }
        }
    }
}

@Composable
fun HomeScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .background(AinganaLime, RoundedCornerShape(13.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "A",
                    color = AinganaDarkText,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Black
                )
            }
            Column(modifier = Modifier.padding(start = 12.dp)) {
                Text(
                    text = "AINGANA",
                    color = AinganaWhite,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 2.sp
                )
                Text(
                    text = "MOBILITÉ & HABITAT",
                    color = AinganaMuted,
                    fontSize = 9.sp,
                    letterSpacing = 2.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "AVANCER ENSEMBLE · BÂTIR DEMAIN",
            color = AinganaLime,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.sp
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "Votre mobilité.",
            color = AinganaWhite,
            fontSize = 40.sp,
            lineHeight = 44.sp,
            fontWeight = FontWeight.Black
        )
        Text(
            text = "Votre habitat.",
            color = AinganaLime,
            fontSize = 40.sp,
            lineHeight = 44.sp,
            fontWeight = FontWeight.Black
        )
        Spacer(modifier = Modifier.height(14.dp))
        Text(
            text = "AINGANA vous accompagne dans vos déplacements et vos projets immobiliers à Madagascar.",
            color = AinganaMuted,
            fontSize = 15.sp,
            lineHeight = 24.sp
        )

        Spacer(modifier = Modifier.height(22.dp))

        Button(
            onClick = { },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = AinganaLime,
                contentColor = AinganaDarkText
            )
        ) {
            Text(text = "Réserver un trajet", fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(10.dp))
        OutlinedButton(
            onClick = { },
            modifier = Modifier.fillMaxWidth(),
            border = BorderStroke(1.dp, Color(0xFF68795A)),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = AinganaWhite)
        ) {
            Text(text = "Explorer les biens", fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(36.dp))

        Text(
            text = "NOS UNIVERS",
            color = AinganaLime,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.sp
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "Tout commence ici",
            color = AinganaWhite,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(14.dp))

        FeatureCard(
            icon = "🚐",
            title = "Transport",
            text = "Des solutions de déplacement individuelles et collectives, selon les services disponibles."
        )
        Spacer(modifier = Modifier.height(12.dp))
        FeatureCard(
            icon = "🏡",
            title = "Immobilier",
            text = "Terrains, maisons, locations et accompagnement de vos projets immobiliers."
        )
        Spacer(modifier = Modifier.height(12.dp))
        FeatureCard(
            icon = "🤝",
            title = "Accompagnement",
            text = "Une équipe à votre écoute pour vous orienter et répondre à vos besoins."
        )
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun FeatureCard(icon: String, title: String, text: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(21.dp),
        colors = CardDefaults.cardColors(containerColor = AinganaPanel)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Text(text = icon, fontSize = 26.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = title,
                color = AinganaLime,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = text,
                color = AinganaMuted,
                fontSize = 13.sp,
                lineHeight = 20.sp
            )
        }
    }
}
