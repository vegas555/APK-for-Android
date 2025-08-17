package com.dubairealty.ai.ui.screens.chat

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun LegalChatScreen(viewModel: LegalChatViewModel = hiltViewModel()) {
	val messages by viewModel.messages.collectAsState()
	var input by remember { mutableStateOf("") }

	Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
		Text("Юридический помощник (ОАЭ)", style = MaterialTheme.typography.titleLarge)
		Spacer(Modifier.height(12.dp))
		LazyColumn(modifier = Modifier.weight(1f)) {
			items(messages) { m ->
				Text(if (m.isUser) "Вы: ${'$'}{m.text}" else "ИИ: ${'$'}{m.text}")
				Spacer(Modifier.height(8.dp))
			}
		}
		Row {
			OutlinedTextField(
				modifier = Modifier.weight(1f),
				value = input,
				onValueChange = { input = it },
				placeholder = { Text("Задайте вопрос по законодательству ОАЭ...") }
			)
			Spacer(Modifier.width(8.dp))
			Button(onClick = { viewModel.send(input); input = "" }, enabled = input.isNotBlank()) { Text("Отправить") }
		}
	}
}