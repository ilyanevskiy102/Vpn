package ru.vpn.amneziapremium

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private const val ACTIVATION_URL =
    "https://relay.llimonix.pw/activate/a49ee4cb7f344d5a"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PremiumInfoApp() }
    }
}

@Composable
fun PremiumInfoApp() {
    val context = LocalContext.current
    val navy = Color(0xFF0D1524)
    val panel = Color(0xFF17243A)
    val blue = Color(0xFF3984F6)
    var activationLink by remember { mutableStateOf(ACTIVATION_URL) }

    MaterialTheme(colorScheme = darkColorScheme(
        primary = Color(0xFF79AEFF),
        background = navy,
        surface = panel,
        onSurface = Color.White
    )) {
        Surface(modifier = Modifier.fillMaxSize(), color = navy) {
            Column(
                modifier = Modifier.fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                Spacer(Modifier.height(18.dp))
                Text("VPN", color = Color(0xFF79AEFF),
                    style = MaterialTheme.typography.displaySmall,
                    fontWeight = FontWeight.Black)
                Text("AMNEZIA PREMIUM", color = Color.White,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold)
                Text(
                    "Ваш доступ к удобному и защищённому интернету",
                    color = Color(0xFFB7C7DD),
                    style = MaterialTheme.typography.bodyLarge
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = panel)
                ) {
                    Column(Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("О сервисе", style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold, color = Color.White)
                        Text(
                            "VPN Amnezia Premium — сервис VPN-доступа. " +
                            "Для подключения используйте персональную ссылку активации.",
                            color = Color(0xFFD4DFEF),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = panel)
                ) {
                    Column(Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Стоимость", style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold, color = Color.White)
                        Text("500 ₽ / Навсегда",
                            color = Color(0xFF79AEFF),
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold)
                        Text(
                            "Оплата любым удобным способом.",
                            color = Color(0xFFD4DFEF),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = panel)
                ) {
                    Column(Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Ссылка для активации", style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold, color = Color.White)
                        Text(
                            "Можно использовать готовую ссылку или вставить свою.",
                            color = Color(0xFFD4DFEF),
                            style = MaterialTheme.typography.bodyMedium
                        )
                        OutlinedTextField(
                            value = activationLink,
                            onValueChange = { activationLink = it },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = false,
                            minLines = 2,
                            label = { Text("Вставьте ссылку активации") },
                            placeholder = { Text("https://...") }
                        )
                    }
                }

                Button(
                    onClick = {
                        val candidate = activationLink.trim()
                        val uri = Uri.parse(candidate)
                        if ((uri.scheme == "https" || uri.scheme == "http") && !uri.host.isNullOrBlank()) {
                            context.startActivity(Intent(Intent.ACTION_VIEW, uri))
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = blue)
                ) {
                    Text("АКТИВИРОВАТЬ VPN",
                        modifier = Modifier.padding(vertical = 7.dp),
                        fontWeight = FontWeight.Bold)
                }

                Text(
                    "Нажимая кнопку, вы откроете страницу активации в браузере.",
                    color = Color(0xFF8194AE),
                    style = MaterialTheme.typography.bodySmall
                )
                Text(
                    "Приложение не собирает и не отправляет персональные данные. " +
                    "Введённая ссылка используется только для открытия в браузере.",
                    color = Color(0xFF8194AE),
                    style = MaterialTheme.typography.bodySmall
                )
                Spacer(Modifier.height(24.dp))
                Text(
                    "Powered by IlyaNevskiy",
                    color = Color(0xFF8194AE),
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Medium
                )
                Spacer(Modifier.height(12.dp))
            }
        }
    }
}
