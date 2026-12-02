
package com.kovaklub.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Purple = Color(0xFF9875FF)
private val Background = Color(0xFF0B0C12)
private val Panel = Color(0xFF181A27)

data class Script(
    val name: String,
    val game: String,
    val description: String,
    val category: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { KovakApp() }
    }
}

@Composable
fun KovakApp() {
    var search by remember { mutableStateOf("") }
    var selected by remember { mutableStateOf("Все") }
    var page by remember { mutableIntStateOf(0) }

    val scripts = listOf(
        Script(
            "Universal Library",
            "Roblox",
            "Каталог универсальных инструментов и ресурсов.",
            "Универсальные"
        ),
        Script(
            "Obby Toolkit",
            "Roblox",
            "Полезные инструменты для изучения Obby.",
            "Инструменты"
        ),
        Script(
            "Studio Resources",
            "Roblox",
            "Материалы и ресурсы для разработчиков.",
            "Разработка"
        )
    )

    val filtered = scripts.filter {
        (selected == "Все" || it.category == selected) &&
        (it.name.contains(search, true) ||
         it.game.contains(search, true))
    }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Purple,
            background = Background,
            surface = Panel
        )
    ) {
        Scaffold(
            containerColor = Background,
            topBar = {
                TopAppBar(
                    title = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Code, null, tint = Purple)
                            Spacer(Modifier.width(10.dp))
                            Text(
                                "KOVAK LUB",
                                fontWeight = FontWeight.Black,
                                letterSpacing = 2.sp
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Background
                    )
                )
            },
            bottomBar = {
                NavigationBar(containerColor = Panel) {
                    val names = listOf("Главная", "Каталог", "Настройки")
                    val icons = listOf(
                        Icons.Default.Home,
                        Icons.Default.Explore,
                        Icons.Default.Settings
                    )

                    names.forEachIndexed { index, name ->
                        NavigationBarItem(
                            selected = page == index,
                            onClick = { page = index },
                            icon = { Icon(icons[index], null) },
                            label = { Text(name) }
                        )
                    }
                }
            }
        ) { padding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Panel, RoundedCornerShape(22.dp))
                            .padding(20.dp)
                    ) {
                        Text(
                            "WELCOME TO",
                            color = Purple,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            "KOVAK LUB",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Black
                        )
                        Text(
                            "Твоя библиотека Roblox-ресурсов",
                            color = Color.LightGray
                        )
                    }
                }

                if (page == 0 || page == 1) {
                    item {
                        OutlinedTextField(
                            value = search,
                            onValueChange = { search = it },
                            modifier = Modifier.fillMaxWidth(),
                            placeholder = { Text("Поиск ресурсов...") },
                            leadingIcon = {
                                Icon(Icons.Default.Search, null)
                            },
                            singleLine = true,
                            shape = RoundedCornerShape(16.dp)
                        )
                    }

                    item {
                        Text(
                            "КАТЕГОРИИ",
                            color = Purple,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    item {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            listOf(
                                "Все",
                                "Универсальные",
                                "Инструменты",
                                "Разработка"
                            ).forEach { category ->
                                FilterChip(
                                    selected = selected == category,
                                    onClick = { selected = category },
                                    label = { Text(category) }
                                )
                            }
                        }
                    }

                    item {
                        Text(
                            "РЕСУРСЫ · ${filtered.size}",
                            fontWeight = FontWeight.Bold
                        )
                    }

                    items(filtered) { script ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    // Открытие карточки добавим следующим этапом.
                                },
                            colors = CardDefaults.cardColors(
                                containerColor = Panel
                            ),
                            shape = RoundedCornerShape(18.dp)
                        ) {
                            Column(Modifier.padding(17.dp)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        Icons.Default.Code,
                                        null,
                                        tint = Purple,
                                        modifier = Modifier.size(32.dp)
                                    )
                                    Spacer(Modifier.width(12.dp))
                                    Column {
                                        Text(
                                            script.name,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            script.game,
                                            color = Color.Gray,
                                            fontSize = 12.sp
                                        )
                                    }
                                }

                                Spacer(Modifier.height(12.dp))

                                Text(
                                    script.description,
                                    color = Color.LightGray,
                                    fontSize = 13.sp
                                )

                                Spacer(Modifier.height(10.dp))

                                Text(
                                    script.category,
                                    color = Purple,
                                    fontSize = 12.sp
                                )
                            }
                        }
                    }
                } else {
                    item {
                        Text(
                            "Настройки",
                            fontSize = 25.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(12.dp))
                        Text("KOVAK LUB · Версия 1.0.0")
                        Text(
                            "Roblox Resource Library",
                            color = Color.Gray
                        )
                    }
                }
            }
        }
    }
}
