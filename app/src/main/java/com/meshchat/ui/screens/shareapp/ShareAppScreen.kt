package com.meshchat.ui.screens.shareapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.meshchat.domain.model.Peer
import com.meshchat.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShareAppScreen() {
    val nearbyDevices = remember { mutableStateListOf<Peer>() }
    var isSharing by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        TopAppBar(
            title = { Text("Share MeshChat", fontWeight = FontWeight.Bold) },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary, titleContentColor = MaterialTheme.colorScheme.onPrimary)
        )
        
        Column(modifier = Modifier.fillMaxSize().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(modifier = Modifier.size(80.dp).clip(CircleShape).background(Amber), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Share, "Share", tint = Charcoal, modifier = Modifier.size(40.dp))
                    }
                    Spacer(Modifier.height(16.dp))
                    Text("Share MeshChat", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    Text("Share this app with nearby devices via Bluetooth so others can join the mesh network without internet.", style = MaterialTheme.typography.bodyMedium, textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
                }
            }
            
            Spacer(Modifier.height(24.dp))
            
            Button(onClick = { isSharing = !isSharing }, modifier = Modifier.fillMaxWidth().height(56.dp), colors = ButtonDefaults.buttonColors(containerColor = if (isSharing) CoralRed else ForestGreen), shape = RoundedCornerShape(12.dp)) {
                Icon(if (isSharing) Icons.Default.Close else Icons.Default.Bluetooth, "Share")
                Spacer(Modifier.width(8.dp))
                Text(if (isSharing) "Stop Sharing" else "Start Sharing", style = MaterialTheme.typography.titleMedium)
            }
            
            Spacer(Modifier.height(24.dp))
            Text("Nearby Devices", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))
            
            if (nearbyDevices.isEmpty()) {
                Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                    Column(modifier = Modifier.padding(32.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Default.BluetoothSearching, "Searching", tint = Gray500, modifier = Modifier.size(48.dp))
                        Spacer(Modifier.height(8.dp))
                        Text("Looking for devices...", color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                    }
                }
            } else {
                LazyColumn { items(nearbyDevices) { ShareDeviceItem(it) } }
            }
            
            Spacer(Modifier.height(16.dp))
            Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Amber.copy(alpha = 0.2f))) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Info, "Info", tint = AmberDark)
                    Spacer(Modifier.width(12.dp))
                    Text("The receiver will need to enable 'Install from unknown sources' in their settings.", style = MaterialTheme.typography.bodySmall, color = AmberDark)
                }
            }
        }
    }
}

@Composable
fun ShareDeviceItem(peer: Peer) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Smartphone, "Device", tint = ForestGreen)
            Spacer(Modifier.width(12.dp))
            Text(peer.pseudonym, modifier = Modifier.weight(1f))
            Button(onClick = { /* Send APK */ }, colors = ButtonDefaults.buttonColors(containerColor = ForestGreen)) { Text("Send") }
        }
    }
}
