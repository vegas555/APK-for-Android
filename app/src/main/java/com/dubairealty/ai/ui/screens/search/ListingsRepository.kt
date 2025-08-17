package com.dubairealty.ai.ui.screens.search

import kotlinx.coroutines.delay
import javax.inject.Inject

interface ListingsRepository {
	suspend fun search(query: String): List<ListingItemUi>
}

class MockListingsRepository @Inject constructor() : ListingsRepository {
	override suspend fun search(query: String): List<ListingItemUi> {
		delay(300)
		return listOf(
			ListingItemUi(
				id = "1",
				title = "Современные апартаменты в Dubai Marina",
				location = "Dubai Marina",
				price = "AED 120,000/год",
				bedsBaths = "2 спальные • 2 санузла",
				imageUrl = "https://images.unsplash.com/photo-1502005229762-cf1b2da7c841?w=800"
			),
			ListingItemUi(
				id = "2",
				title = "Вилла в Palm Jumeirah с видом на море",
				location = "Palm Jumeirah",
				price = "AED 8,500,000",
				bedsBaths = "5 спален • 6 санузлов",
				imageUrl = "https://images.unsplash.com/photo-1501183638710-841dd1904471?w=800"
			)
		)
	}
}