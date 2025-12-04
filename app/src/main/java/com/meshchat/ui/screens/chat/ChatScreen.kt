package com.meshchat.ui.screens.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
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
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.meshchat.domain.model.Message
import com.meshchat.domain.model.MessageType
import com.meshchat.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(peerId: String, navController: NavController) {
    val peerPseudonym = peerId
    var messageText by remember { mutableStateOf("") }
    val messages = remember { mutableStateListOf<Message>() }
    val listState = rememberLazyListState()
    val myPseudonym = "Swift-Fox-42"

    Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        TopAppBar(
            title = { Column { Text(peerPseudonym, fontWeight = FontWeight.Bold); Text("Nearby", style = MaterialTheme.typography.bodySmall) } },
            navigationIcon = { IconButton(onClick = { navController.popBackStack() }) { Icon(Icons.Default.ArrowBack, "Back", tint = MaterialTheme.colorScheme.onPrimary) } },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary, titleContentColor = MaterialTheme.colorScheme.onPrimary)
        )
        
        LazyColumn(modifier = Modifier.weight(1f).fillMaxWidth().padding(horizontal = 16.dp), state = listState, reverseLayout = true) {
            items(messages.reversed()) { msg ->
                MessageBubble(message = msg, isMe = msg.from == myPseudonym)
            }
        }
        
        Surface(shadowElevation = 8.dp) {
            Row(modifier = Modifier.fillMaxWidth().padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { /* Image picker */ }) { Icon(Icons.Default.Image, "Attach image", tint = ForestGreen) }
                OutlinedTextField(
                    value = messageText, onValueChange = { messageText = it }, modifier = Modifier.weight(1f),
                    placeholder = { Text("Type a message") }, shape = RoundedCornerShape(24.dp), singleLine = true
                )
                Spacer(Modifier.width(8.dp))
                FloatingActionButton(onClick = {
                    if (messageText.isNotBlank()) {
                        messages.add(Message(from = myPseudonym, to = peerPseudonym, type = MessageType.TEXT, payload = messageText))
                        messageText = ""
                    }
                }, containerColor = Amber) { Icon(Icons.Default.Send, "Send", tint = Charcoal) }
            }
        }
    }
}

@Composable
fun MessageBubble(message: Message, isMe: Boolean) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = if (isMe) Arrangement.End else Arrangement.Start) {
        Card(
            modifier = Modifier.widthIn(max = 280.dp),
            colors = CardDefaults.cardColors(containerColor = if (isMe) ForestGreen else MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp, bottomStart = if (isMe) 16.dp else 4.dp, bottomEnd = if (isMe) 4.dp else 16.dp)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(message.payload, color = if (isMe) OffWhite else MaterialTheme.colorScheme.onSurface)
                if (message.hops > 0) {
                    Text("via ${message.hops} hop(s)", style = MaterialTheme.typography.labelSmall, color = if (isMe) OffWhite.copy(alpha = 0.7f) else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
                }
            }
        }
    }
}
