package com.meshchat.ui.screens.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.meshchat.ui.theme.*
import com.meshchat.util.PseudonymGenerator

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen() {
    var pseudonym by remember { mutableStateOf("Swift-Fox-42") }
    var showClearDialog by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        TopAppBar(
            title = { Text("Settings", fontWeight = FontWeight.Bold) },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary, titleContentColor = MaterialTheme.colorScheme.onPrimary)
        )
        
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(modifier = Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(modifier = Modifier.size(80.dp).clip(CircleShape).background(ForestGreen), contentAlignment = Alignment.Center) {
                        Text(pseudonym.take(2).uppercase(), style = MaterialTheme.typography.headlineMedium, color = OffWhite, fontWeight = FontWeight.Bold)
                    }
                    Spacer(Modifier.height(12.dp))
                    Text("Your Identity", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                    Text(pseudonym, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                }
            }
            
            Spacer(Modifier.height(16.dp))
            
            Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column {
                    SettingsItem(icon = Icons.Default.Refresh, title = "Regenerate Identity", subtitle = "Get a new random pseudonym", onClick = { pseudonym = PseudonymGenerator.generate() })
                    HorizontalDivider()
                    SettingsItem(icon = Icons.Default.DeleteForever, title = "Clear All Data", subtitle = "Delete all messages and reset app", onClick = { showClearDialog = true }, isDestructive = true)
                }
            }
            
            Spacer(Modifier.height(16.dp))
            
            Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column {
                    SettingsItem(icon = Icons.Default.Info, title = "About MeshChat", subtitle = "Version 1.0.0", onClick = { })
                    HorizontalDivider()
                    SettingsItem(icon = Icons.Default.Code, title = "Open Source", subtitle = "View licenses and source code", onClick = { })
                }
            }
            
            Spacer(Modifier.weight(1f))
            Text("MeshChat - Offline Mesh Messaging", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f), modifier = Modifier.align(Alignment.CenterHorizontally))
        }
    }

    if (showClearDialog) {
        AlertDialog(
            onDismissRequest = { showClearDialog = false },
            title = { Text("Clear All Data?") },
            text = { Text("This will delete all messages and reset your identity. This cannot be undone.") },
            confirmButton = { TextButton(onClick = { showClearDialog = false }) { Text("Clear", color = CoralRed) } },
            dismissButton = { TextButton(onClick = { showClearDialog = false }) { Text("Cancel") } }
        )
    }
}

@Composable
fun SettingsItem(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, subtitle: String, onClick: () -> Unit, isDestructive: Boolean = false) {
    Row(modifier = Modifier.fillMaxWidth().clickable(onClick = onClick).padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, title, tint = if (isDestructive) CoralRed else ForestGreen)
        Spacer(Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleMedium, color = if (isDestructive) CoralRed else MaterialTheme.colorScheme.onSurface)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
        }
        Icon(Icons.Default.ChevronRight, "Navigate", tint = Gray500)
    }
}
