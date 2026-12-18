package com.rawasem.wasla.passenger

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val WaslaOrange = Color(0xFFF58220)
private val WaslaBrown = Color(0xFF542313)
private val WaslaCream = Color(0xFFFFF8EF)
private val Ink = Color(0xFF26211E)
private val Muted = Color(0xFF82766E)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { WaslaPassengerApp() }
    }
}

@Composable
fun WaslaPassengerApp() {
    var currentTab by remember { mutableStateOf("home") }
    var pickup by remember { mutableStateOf("موقعي الحالي") }
    var destination by remember { mutableStateOf("") }
    var rideRequested by remember { mutableStateOf(false) }

    MaterialTheme(colorScheme = lightColorScheme(
        primary = WaslaOrange, secondary = WaslaBrown, background = WaslaCream,
        surface = Color.White, onPrimary = Color.White, onSurface = Ink
    )) {
        Surface(Modifier.fillMaxSize(), color = WaslaCream) {
            Column(Modifier.fillMaxSize()) {
                when (currentTab) {
                    "home" -> HomeScreen(
                        pickup, { pickup = it }, destination, { destination = it },
                        rideRequested, { rideRequested = it }
                    )
                    "trips" -> SimplePage("رحلاتي", "ستظهر هنا رحلاتك السابقة والحالية.")
                    else -> SimplePage("حسابي", "إدارة بياناتك وطرق التواصل والإعدادات.")
                }
                Spacer(Modifier.weight(1f))
                NavigationBar(containerColor = Color.White) {
                    NavigationBarItem(selected = currentTab == "home", onClick = { currentTab = "home" },
                        icon = { Text("⌂", fontSize = 22.sp) }, label = { Text("الرئيسية") })
                    NavigationBarItem(selected = currentTab == "trips", onClick = { currentTab = "trips" },
                        icon = { Text("◷", fontSize = 22.sp) }, label = { Text("رحلاتي") })
                    NavigationBarItem(selected = currentTab == "profile", onClick = { currentTab = "profile" },
                        icon = { Text("●", fontSize = 18.sp) }, label = { Text("حسابي") })
                }
            }
        }
    }
}

@Composable
private fun HomeScreen(
    pickup: String, onPickup: (String) -> Unit,
    destination: String, onDestination: (String) -> Unit,
    requested: Boolean, onRequested: (Boolean) -> Unit
) {
    Column(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        Row(Modifier.fillMaxWidth().padding(top = 22.dp, bottom = 18.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("مرحباً بك في", color = Muted, fontSize = 14.sp)
                Text("وصلة", color = WaslaBrown, fontSize = 30.sp, fontWeight = FontWeight.ExtraBold)
            }
            Box(Modifier.size(48.dp).background(WaslaOrange, RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center) {
                Text("W", color = Color.White, fontWeight = FontWeight.Black, fontSize = 25.sp)
            }
        }

        Text("إلى أين نذهب اليوم؟", fontSize = 23.sp, fontWeight = FontWeight.Bold, color = Ink)
        Text("مشوارك يبدأ بخطوة.", color = Muted, modifier = Modifier.padding(top = 5.dp, bottom = 16.dp))

        // Map preview placeholder; live map and GPS hookup are the next integration step.
        Box(Modifier.fillMaxWidth().height(190.dp).background(Color(0xFFE9E1D7), RoundedCornerShape(22.dp)),
            contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("⌖", fontSize = 42.sp, color = WaslaBrown)
                Text("خريطة رحلتك", fontWeight = FontWeight.Bold, color = WaslaBrown)
                Text("سيظهر موقعك ومسار الرحلة هنا", color = Muted, fontSize = 12.sp)
            }
        }

        Spacer(Modifier.height(18.dp))
        Card(colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(20.dp), elevation = CardDefaults.cardElevation(2.dp)) {
            Column(Modifier.padding(16.dp)) {
                LocationField("نقطة الانطلاق", pickup, onPickup, "●")
                HorizontalDivider(color = Color(0xFFF0EAE4), modifier = Modifier.padding(vertical = 12.dp))
                LocationField("الوجهة", destination, onDestination, "◆")
            }
        }
        Spacer(Modifier.height(16.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("نوع الرحلة", fontWeight = FontWeight.Bold, color = Ink)
            Spacer(Modifier.weight(1f))
            Surface(color = Color(0xFFFFE7D2), shape = RoundedCornerShape(30.dp)) {
                Text("اقتصادي  ·  قريباً خيارات أكثر", color = WaslaBrown,
                    fontSize = 11.sp, modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp))
            }
        }
        Spacer(Modifier.height(16.dp))
        Button(
            onClick = { onRequested(true) },
            enabled = destination.isNotBlank(),
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = WaslaOrange, disabledContainerColor = Color(0xFFE5C7AE))
        ) {
            Text("ابحث عن سيارة", fontSize = 17.sp, fontWeight = FontWeight.Bold)
        }
        if (requested) {
            Text("تم تسجيل طلب تجريبي. ربط الطلبات بالسائقين والخادم قيد التطوير.",
                color = WaslaBrown, fontSize = 12.sp, modifier = Modifier.padding(top = 10.dp))
        }
        Text("آمن • واضح • على الطريق", color = Muted, fontSize = 11.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally).padding(top = 14.dp))
    }
}

@Composable
private fun LocationField(label: String, value: String, onValue: (String) -> Unit, marker: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(34.dp).background(WaslaCream, CircleShape), contentAlignment = Alignment.Center) {
            Text(marker, color = WaslaOrange, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(label, color = Muted, fontSize = 11.sp)
            BasicTextField(value = value, onValueChange = onValue,
                singleLine = true, textStyle = androidx.compose.ui.text.TextStyle(
                    color = Ink, fontSize = 15.sp, fontWeight = FontWeight.Medium
                ), modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                decorationBox = { inner ->
                    if (value.isEmpty()) Text("اكتب العنوان أو المكان", color = Color(0xFFB6AAA1), fontSize = 14.sp)
                    inner()
                })
        }
    }
}

@Composable
private fun SimplePage(title: String, subtitle: String) {
    Column(Modifier.fillMaxSize().padding(24.dp)) {
        Text(title, fontSize = 28.sp, fontWeight = FontWeight.ExtraBold, color = WaslaBrown)
        Text(subtitle, color = Muted, modifier = Modifier.padding(top = 10.dp))
    }
}
