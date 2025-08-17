package com.dubairealty.ai.data.models

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class SearchRequest(
	val query: String,
	val page: Int = 1,
	val pageSize: Int = 20
)

@JsonClass(generateAdapter = true)
data class SearchResponse(
	val items: List<ListingDto> = emptyList()
)

@JsonClass(generateAdapter = true)
data class ListingDto(
	val id: String,
	val title: String,
	val location: String,
	val price: String,
	@JvmField @Json(name = "beds") val numberOfBedrooms: Int? = null,
	@Json(name = "baths") val numberOfBathrooms: Int? = null,
	@Json(name = "image") val imageUrl: String? = null
)