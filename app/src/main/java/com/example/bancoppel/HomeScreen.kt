package com.example.bancoppel

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bancoppel.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(onBackToLogin: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Text(
                            "BanCoppel",
                            color = Color(0xFF004691),
                            fontWeight = FontWeight.Bold,
                            fontSize = 22.sp
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackToLogin) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Regresar", tint = Color(0xFF5C2D91))
                    }
                },
                actions = {
                    Box(
                        modifier = Modifier
                            .padding(end = 16.dp)
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(Color.LightGray)
                    ) {
                        Icon(
                            Icons.Default.Person,
                            contentDescription = "Profile",
                            modifier = Modifier.fillMaxSize().padding(4.dp),
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 8.dp
            ) {
                NavigationBarItem(
                    selected = true,
                    onClick = { },
                    icon = { Icon(Icons.Default.Home, contentDescription = null) },
                    label = { Text("Inicio") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFF5C2D91),
                        selectedTextColor = Color(0xFF5C2D91),
                        indicatorColor = Color(0xFFF3E5F5)
                    )
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { },
                    icon = { Icon(Icons.Default.SwapHoriz, contentDescription = null) },
                    label = { Text("Transferir") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { },
                    icon = { Icon(Icons.Default.CreditCard, contentDescription = null) },
                    label = { Text("Tarjetas") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { },
                    icon = { Icon(Icons.Default.Person, contentDescription = null) },
                    label = { Text("Perfil") }
                )
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color(0xFFF8F9FE))
                .padding(horizontal = 20.dp)
        ) {
            Spacer(modifier = Modifier.height(20.dp))
            
            Text("Buenos días,", color = Color.Gray, fontSize = 16.sp)
            Text("Gilberto", fontWeight = FontWeight.Bold, fontSize = 28.sp, color = Color.Black)
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Credit Card Component
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            brush = Brush.linearGradient(
                                colors = listOf(Color(0xFFFF80AB), Color(0xFF7E57C2), Color(0xFF512DA8))
                            )
                        )
                        .padding(24.dp)
                ) {
                    Column(modifier = Modifier.fillMaxSize()) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("SALDO DISPONIBLE", color = Color.White.copy(alpha = 0.8f), fontSize = 14.sp)
                            Icon(Icons.Default.Wifi, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                        }
                        
                        Text(
                            "$512,767.89",
                            color = Color.White,
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )
                        
                        Spacer(modifier = Modifier.weight(1f))
                        
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("••••  ••••  ••••  4291", color = Color.White, fontSize = 18.sp, letterSpacing = 2.sp)
                            Box(
                                modifier = Modifier
                                    .size(40.dp, 24.dp)
                                    .background(Color.White.copy(alpha = 0.2f), RoundedCornerShape(4.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Row {
                                    Box(modifier = Modifier.size(12.dp).clip(CircleShape).background(Color(0xFFEB001B)))
                                    Box(modifier = Modifier.size(12.dp).clip(CircleShape).background(Color(0xFFF79E1B)).offset(x = (-4).dp))
                                }
                            }
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Quick Actions
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                ActionButton(modifier = Modifier.weight(1f), icon = Icons.Default.Payments, text = "Pagar")
                ActionButton(modifier = Modifier.weight(1f), icon = Icons.Default.AddCard, text = "Recargar")
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("ÚLTIMOS MOVIMIENTOS", fontWeight = FontWeight.Bold, color = Color.Gray, fontSize = 14.sp)
                TextButton(onClick = { }) {
                    Text("Ver todo", color = Color(0xFF5C2D91))
                }
            }
            
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(transactions) { transaction ->
                    TransactionItem(transaction)
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Button(
                onClick = onBackToLogin,
                modifier = Modifier.fillMaxWidth().height(48.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5C2D91)),
                shape = RoundedCornerShape(24.dp)
            ) {
                Text("Regresar al Inicio de sesión")
            }
        }
    }
}

data class Transaction(
    val name: String,
    val date: String,
    val amount: String,
    val isPositive: Boolean,
    val icon: ImageVector
)

val transactions = listOf(
    Transaction("Mercado Libre", "12 Oct 2023", "-$1,240.00", false, Icons.Default.ShoppingBag),
    Transaction("Amazon", "10 Oct 2023", "-$549.90", false, Icons.Default.Cloud),
    Transaction("Walmart", "08 Oct 2023", "-$2,105.15", false, Icons.Default.Storefront),
    Transaction("Transferencia Recibida", "05 Oct 2023", "+$15,000.00", true, Icons.Default.AccountBalanceWallet)
)

@Composable
fun ActionButton(modifier: Modifier, icon: ImageVector, text: String) {
    Surface(
        modifier = modifier.height(60.dp),
        shape = RoundedCornerShape(12.dp),
        color = Color.White,
        shadowElevation = 2.dp
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier.size(36.dp).clip(RoundedCornerShape(8.dp)).background(Color(0xFFF3E5F5)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = Color(0xFF5C2D91), modifier = Modifier.size(20.dp))
            }
            Text(text, fontWeight = FontWeight.Medium, color = Color.DarkGray)
        }
    }
}

@Composable
fun TransactionItem(transaction: Transaction) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = Color.White
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(40.dp).clip(CircleShape).background(Color(0xFFF5F5F5)),
                contentAlignment = Alignment.Center
            ) {
                Icon(transaction.icon, contentDescription = null, tint = Color.Gray)
            }
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(transaction.name, fontWeight = FontWeight.Bold, color = Color.Black)
                Text(transaction.date, color = Color.Gray, fontSize = 12.sp)
            }
            
            Text(
                transaction.amount,
                fontWeight = FontWeight.Bold,
                color = if (transaction.isPositive) Color(0xFF00BFA5) else Color.Black
            )
        }
    }
}
