package com.dubairealty.ai.di

import com.dubairealty.ai.BuildConfig
import com.dubairealty.ai.data.repository.AggregatorListingsRepository
import com.dubairealty.ai.ui.screens.search.ListingsRepository
import com.dubairealty.ai.ui.screens.search.MockListingsRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {
	@Provides
	@Singleton
	fun provideListingsRepository(aggregator: AggregatorListingsRepository): ListingsRepository {
		return if (BuildConfig.AGGREGATOR_BASE_URL.contains("your-aggregator")) {
			MockListingsRepository()
		} else {
			aggregator
		}
	}
}