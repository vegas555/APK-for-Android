package com.dubairealty.ai.ui.screens.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
	private val listingsRepository: ListingsRepository
) : ViewModel() {
	private val _uiState = MutableStateFlow(SearchUiState())
	val uiState: StateFlow<SearchUiState> = _uiState

	fun onQueryChange(newQuery: String) {
		_uiState.update { it.copy(query = newQuery) }
	}

	fun search() {
		viewModelScope.launch {
			val results = listingsRepository.search(_uiState.value.query)
			_uiState.update { it.copy(results = results) }
		}
	}
}

data class SearchUiState(
	val query: String = "",
	val results: List<ListingItemUi> = emptyList()
)

data class ListingItemUi(
	val id: String,
	val title: String,
	val location: String,
	val price: String,
	val bedsBaths: String,
	val imageUrl: String
)