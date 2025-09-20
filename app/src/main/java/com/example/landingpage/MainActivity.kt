package com.example.landingpage

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.landingpage.ui.theme.EntroGroupTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EntroGroupTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    var screen by remember { mutableStateOf("home") }

                    when (screen) {
                        "home" -> LandingPage(onNavigate = { screen = it })
                        "products" -> ProductsScreen(onBack = { screen = "home" })
                        "contact" -> ContactScreen(onBack = { screen = "home" })
                        else -> LandingPage(onNavigate = { screen = it })
                    }
                }
            }
        }
    }
}

/* -------------------
   Composables
   ------------------- */

@Composable
fun LandingPage(onNavigate: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        Header(onNavigate)
        HeroSection(onNavigate)
        AboutSection()
        FeaturedProducts(onNavigate)
        ServicesSection()
        TestimonialsSection()
        WhyChooseUs()
        FinalCTA(onNavigate)
        Footer()
    }
}

@Composable
fun Header(onNavigate: (String) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("EntroGroup", fontWeight = FontWeight.Bold, fontSize = 20.sp)
        Spacer(Modifier.weight(1f))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Services", modifier = Modifier.clickable { /* scroll to section in advanced version */ })
            Text("Products", modifier = Modifier.clickable { onNavigate("products") })
            Text("About", modifier = Modifier.clickable { /* scroll to About */ })
            Text("Contact", modifier = Modifier.clickable { onNavigate("contact") })
            Button(onClick = { onNavigate("contact") }) { Text("Get a Quote") }
        }
    }
}

@Composable
fun HeroSection(onNavigate: (String) -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.primary)
            .padding(28.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Text(
                "Empowering Your Business with Technology",
                color = MaterialTheme.colorScheme.onPrimary,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(8.dp))
            Text(
                "From web & app dev to ready-to-buy products — we do it all.",
                color = MaterialTheme.colorScheme.onPrimary,
                fontSize = 16.sp
            )
            Spacer(Modifier.height(16.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(onClick = { onNavigate("products") }) { Text("Shop Products") }
                OutlinedButton(onClick = { onNavigate("contact") }) { Text("Request a Quote") }
            }
        }
    }
}

@Composable
fun AboutSection() {
    Column(modifier = Modifier.padding(16.dp)) {
        SectionHeader("What We Do")
        Text("We provide Web Development, App Development, Web Design, and Content Writing services.")
    }
}

@Composable
fun FeaturedProducts(onNavigate: (String) -> Unit) {
    Column(modifier = Modifier.padding(16.dp)) {
        SectionHeader("Top Products")
        ProductCard("Website Template", "$199", onBuy = { onNavigate("products") })
        ProductCard("Mobile App Starter", "$299", onBuy = { onNavigate("products") })
        ProductCard("Content Package", "$99", onBuy = { onNavigate("products") })
    }
}

@Composable
fun ServicesSection() {
    Column(modifier = Modifier.padding(16.dp)) {
        SectionHeader("Our Services")
        ServiceCard("Web Development", "Building responsive and modern websites.")
        ServiceCard("App Development", "Cross-platform apps for Android & iOS.")
        ServiceCard("Web Design", "Clean, modern UI/UX design.")
    }
}

@Composable
fun TestimonialsSection() {
    Column(modifier = Modifier.padding(16.dp)) {
        SectionHeader("What Our Clients Say")
        TestimonialCard("Sahil", "EntroGroup transformed our business with a great website!")
        TestimonialCard("Sagar", "Excellent support and fast delivery.")
    }
}

@Composable
fun WhyChooseUs() {
    Column(modifier = Modifier.padding(16.dp)) {
        SectionHeader("Why Choose EntroGroup")
        Text("✔ 20+ Projects Delivered")
        Text("✔ 10+ Happy Clients")
        Text("✔ 5+ Years Experience")
    }
}

@Composable
fun FinalCTA(onNavigate: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.secondary)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Ready to grow with us?", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSecondary)
        Spacer(Modifier.height(12.dp))
        Button(onClick = { onNavigate("contact") }) { Text("Get in Touch") }
    }
}

@Composable
fun Footer() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF1A2634))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("EntroGroup & Co", color = Color.White)
        Text("Email: admin@entrogroup.in", color = Color.White)
        Text("© ${java.time.Year.now().value} EntroGroup. All rights reserved.", color = Color.White, fontSize = 12.sp)
    }
}

/* --- small reusable components --- */

@Composable fun SectionHeader(title: String) { Text(title, fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 8.dp)) }

@Composable
fun ProductCard(name: String, price: String, onBuy: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp), shape = RoundedCornerShape(8.dp)) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(64.dp).background(Color.LightGray))
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(name, fontWeight = FontWeight.Bold)
                Text(price, color = Color.Gray)
            }
            Button(onClick = onBuy) { Text("Buy Now") }
        }
    }
}

@Composable
fun ServiceCard(title: String, description: String) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp), shape = RoundedCornerShape(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, fontWeight = FontWeight.Bold)
            Text(description, color = Color.Gray)
        }
    }
}

@Composable
fun TestimonialCard(name: String, feedback: String) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("\"$feedback\"", style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(6.dp))
            Text("- $name", fontWeight = FontWeight.Bold)
        }
    }
}

/* --- Simple "screens" (products/contact) --- */

@Composable
fun ProductsScreen(onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("Products", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.weight(1f))
            Text("Back", modifier = Modifier.clickable { onBack() })
        }
        // sample product list
        ProductCard("Website Template", "$99", {})
        ProductCard("Mobile App Starter", "$299", {})
        ProductCard("Content Package", "$59", {})
    }
}

@Composable
fun ContactScreen(onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text("Contact", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.weight(1f))
            Text("Back", modifier = Modifier.clickable { onBack() })
        }
        Spacer(Modifier.height(12.dp))
        Text("Email: admin@entrogroup.in")
        Spacer(Modifier.height(8.dp))
        Text("Address: Haryana, India")
        Spacer(Modifier.height(16.dp))
        Button(onClick = { /* open email intent in production */ }) { Text("Send Email") }
    }
}
