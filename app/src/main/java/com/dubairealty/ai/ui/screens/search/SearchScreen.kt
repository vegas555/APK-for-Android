package com.dubairealty.ai.ui.screens.search

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.icons.Icons
import androidx.compose.material3.icons.filled.FilterList
import androidx.compose.material3.icons.filled.Send
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.rememberAsyncImagePainter

@Composable
fun SearchScreen(
	onOpenChat: () -> Unit,
	viewModel: SearchViewModel = hiltViewModel()
) {
	val state by viewModel.uiState.collectAsState()

	Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
		TopBar(onOpenChat)
		Spacer(Modifier.height(12.dp))
		FilterBar(state.query, onQueryChange = viewModel::onQueryChange, onSearch = viewModel::search)
		Spacer(Modifier.height(12.dp))
		LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxSize()) {
			items(state.results) { item ->
				ListingCard(item)
			}
		}
	}
}

@Composable
private fun TopBar(onOpenChat: () -> Unit) {
	Row(
		modifier = Modifier.fillMaxWidth(),
		horizontalArrangement = Arrangement.SpaceBetween,
		verticalAlignment = Alignment.CenterVertically
	) {
		Text("Недвижимость Дубая", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
		TextButton(onClick = onOpenChat) { Text("Юр. чат") }
	}
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun FilterBar(query: String, onQueryChange: (String) -> Unit, onSearch: () -> Unit) {
	Row(verticalAlignment = Alignment.CenterVertically) {
		OutlinedTextField(
			modifier = Modifier.weight(1f),
			value = query,
			onValueChange = onQueryChange,
			placeholder = { Text("Поиск: район, количество комнат...") }
		)
		Spacer(Modifier.width(8.dp))
		IconButton(onClick = onSearch) { Icon(Icons.Default.Send, contentDescription = null) }
		IconButton(onClick = { /* open filters */ }) { Icon(Icons.Default.FilterList, contentDescription = null) }
	}
}

@Composable
private fun ListingCard(item: ListingItemUi) {
	Card(
		elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
		colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
		modifier = Modifier.fillMaxWidth().clickable { /* open details */ }
	) {
		Row(modifier = Modifier.fillMaxWidth().padding(12.dp)) {
			Image(
				painter = rememberAsyncImagePainter(model = item.imageUrl),
				contentDescription = null,
				modifier = Modifier.size(96.dp),
				contentScale = ContentScale.Crop
			)
			Spacer(Modifier.width(12.dp))
			Column(modifier = Modifier.weight(1f)) {
				Text(item.title, style = MaterialTheme.typography.titleMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
				Spacer(Modifier.height(4.dp))
				Text(item.location, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
				Spacer(Modifier.height(8.dp))
				Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
					Text(item.price, fontWeight = FontWeight.SemiBold)
					Text(item.bedsBaths)
				}
			}
		}
	}
}