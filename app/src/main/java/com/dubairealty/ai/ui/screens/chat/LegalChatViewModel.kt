package com.dubairealty.ai.ui.screens.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LegalChatViewModel @Inject constructor(
	private val legalAiService: LegalAiService
) : ViewModel() {
	private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
	val messages: StateFlow<List<ChatMessage>> = _messages

	fun send(text: String) {
		if (text.isBlank()) return
		_messages.update { it + ChatMessage(true, text) }
		viewModelScope.launch {
			val answer = legalAiService.answerUaeLaw(text)
			_messages.update { it + ChatMessage(false, answer) }
		}
	}
}

data class ChatMessage(val isUser: Boolean, val text: String)

interface LegalAiService {
	suspend fun answerUaeLaw(question: String): String
}

class MockLegalAiService @Inject constructor() : LegalAiService {
	override suspend fun answerUaeLaw(question: String): String =
		"Это демонстрационный ответ. Для точных советов обратитесь к лицензированному юристу ОАЭ."
}