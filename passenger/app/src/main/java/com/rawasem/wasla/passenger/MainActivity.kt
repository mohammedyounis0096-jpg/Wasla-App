package com.rawasem.wasla.passenger

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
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

private val Orange = Color(0xFFF58220)
private val Brown = Color(0xFF542313)
private val Cream = Color(0xFFFFF8EF)
private val Ink = Color(0xFF26211E)
private val Muted = Color(0xFF82766E)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PassengerApp() }
    }
}

@Composable
private fun PassengerApp() {
    var tab by remember { mutableStateOf(0) }
    var from by remember { mutableStateOf("موقعي الحالي") }
    var to by remember { mutableStateOf("") }
    var submitted by remember { mutableStateOf(false) }
    MaterialTheme(colorScheme = lightColorScheme(primary = Orange, secondary = Brown, background = Cream, surface = Color.White)) {
        Column(Modifier.fillMaxSize().background(Cream)) {
            when (tab) {
                0 -> Home(from, { from = it }, to, { to = it }, submitted, { submitted = it })
                1 -> Page("رحلاتي", "ستظهر هنا رحلاتك السابقة والحالية.")
                else -> Page("حسابي", "إدارة بياناتك وإعدادات حسابك.")
            }
            Spacer(Modifier.weight(1f))
            NavigationBar(containerColor = Color.White) {
                NavigationBarItem(selected = tab == 0, onClick = { tab = 0 }, icon = { Text("⌂", fontSize = 22.sp) }, label = { Text("الرئيسية") })
                NavigationBarItem(selected = tab == 1, onClick = { tab = 1 }, icon = { Text("◷", fontSize = 22.sp) }, label = { Text("رحلاتي") })
                NavigationBarItem(selected = tab == 2, onClick = { tab = 2 }, icon = { Text("●") }, label = { Text("حسابي") })
            }
        }
    }
}

@Composable
private fun Home(from: String, onFrom: (String) -> Unit, to: String, onTo: (String) -> Unit, submitted: Boolean, onSubmitted: (Boolean) -> Unit) {
    Column(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        Row(Modifier.fillMaxWidth().padding(top = 22.dp, bottom = 18.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("مرحباً بك في", color = Muted, fontSize = 14.sp)
                Text("وصلة", color = Brown, fontSize = 30.sp, fontWeight = FontWeight.ExtraBold)
            }
            Box(Modifier.size(48.dp).background(Orange, RoundedCornerShape(16.dp)), contentAlignment = Alignment.Center) {
                Text("W", color = Color.White, fontWeight = FontWeight.Black, fontSize = 25.sp)
            }
        }
        Text("إلى أين نذهب اليوم؟", fontSize = 23.sp, fontWeight = FontWeight.Bold, color = Ink)
        Text("مشوارك يبدأ بخطوة.", color = Muted, modifier = Modifier.padding(top = 5.dp, bottom = 16.dp))
        Box(Modifier.fillMaxWidth().height(190.dp).background(Color(0xFFE9E1D7), RoundedCornerShape(22.dp)), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("⌖", fontSize = 42.sp, color = Brown)
                Text("خريطة رحلتك", fontWeight = FontWeight.Bold, color = Brown)
                Text("سيظهر موقعك ومسار الرحلة هنا", color = Muted, fontSize = 12.sp)
            }
        }
        Spacer(Modifier.height(18.dp))
        Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(20.dp), elevation = CardDefaults.cardElevation(2.dp)) {
            Column(Modifier.padding(16.dp)) {
                LocationInput("نقطة الانطلاق", from, onFrom, "●")
                HorizontalDivider(color = Color(0xFFF0EAE4), modifier = Modifier.padding(vertical = 12.dp))
                LocationInput("الوجهة", to, onTo, "◆")
            }
        }
        Spacer(Modifier.height(16.dp))
        Text("نوع الرحلة", fontWeight = FontWeight.Bold, color = Ink)
        Spacer(Modifier.height(10.dp))
        Surface(color = Color(0xFFFFE7D2), shape = RoundedCornerShape(30.dp)) {
            Text("اقتصادي  ·  خيارات أكثر قريباً", color = Brown, fontSize = 12.sp, modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp))
        }
        Spacer(Modifier.height(18.dp))
        Button(onClick = { onSubmitted(true) }, enabled = to.isNotBlank(), modifier = Modifier.fillMaxWidth().height(56.dp), shape = RoundedCornerShape(16.dp)) {
            Text("ابحث عن سيارة", fontSize = 17.sp, fontWeight = FontWeight.Bold)
        }
        if (submitted) Text("تم تسجيل طلب تجريبي. ربط الطلبات بالسائقين قيد التطوير.", color = Brown, fontSize = 12.sp, modifier = Modifier.padding(top = 10.dp))
        Text("آمن • واضح • على الطريق", color = Muted, fontSize = 11.sp, modifier = Modifier.align(Alignment.CenterHorizontally).padding(top = 14.dp))
    }
}

@Composable
private fun LocationInput(label: String, value: String, onValue: (String) -> Unit, marker: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(34.dp).background(Cream, CircleShape), contentAlignment = Alignment.Center) { Text(marker, color = Orange, fontWeight = FontWeight.Bold) }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(label, color = Muted, fontSize = 11.sp)
            BasicTextField(value, onValueChange = onValue, singleLine = true,
                textStyle = androidx.compose.ui.text.TextStyle(color = Ink, fontSize = 15.sp, fontWeight = FontWeight.Medium),
                modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                decorationBox = { inner -> if (value.isEmpty()) Text("اكتب العنوان أو المكان", color = Color(0xFFB6AAA1), fontSize = 14.sp); inner() })
        }
    }
}

@Composable
private fun Page(title: String, subtitle: String) {
    Column(Modifier.fillMaxSize().padding(24.dp)) {
        Text(title, fontSize = 28.sp, fontWeight = FontWeight.ExtraBold, color = Brown)
        Text(subtitle, color = Muted, modifier = Modifier.padding(top = 10.dp))
    }
}
