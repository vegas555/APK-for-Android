package com.dubairealty.ai.di

import com.dubairealty.ai.ui.screens.chat.LegalAiService
import com.dubairealty.ai.ui.screens.chat.MockLegalAiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ChatModule {
	@Provides
	@Singleton
	fun provideLegalAiService(): LegalAiService = MockLegalAiService()
}