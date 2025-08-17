package com.dubairealty.ai.data.network

import com.dubairealty.ai.data.models.SearchRequest
import com.dubairealty.ai.data.models.SearchResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface AggregatorService {
	@POST("search")
	suspend fun search(@Body request: SearchRequest): SearchResponse
}