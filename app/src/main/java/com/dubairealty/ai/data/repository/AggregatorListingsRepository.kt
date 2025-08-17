package com.dubairealty.ai.data.repository

import com.dubairealty.ai.data.models.SearchRequest
import com.dubairealty.ai.data.network.AggregatorService
import com.dubairealty.ai.ui.screens.search.ListingItemUi
import com.dubairealty.ai.ui.screens.search.ListingsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class AggregatorListingsRepository @Inject constructor(
	private val service: AggregatorService
) : ListingsRepository {
	override suspend fun search(query: String): List<ListingItemUi> = withContext(Dispatchers.IO) {
		return@withContext try {
			val resp = service.search(SearchRequest(query = query))
			resp.items.map { dto ->
				ListingItemUi(
					id = dto.id,
					title = dto.title,
					location = dto.location,
					price = dto.price,
					bedsBaths = listOfNotNull(
						dto.numberOfBedrooms?.let { "${'$'}it спальни" },
						dto.numberOfBathrooms?.let { "${'$'}it санузла" }
					).joinToString(" • ").ifBlank { "—" },
					imageUrl = dto.imageUrl ?: ""
				)
			}
		} catch (t: Throwable) {
			emptyList()
		}
	}
}