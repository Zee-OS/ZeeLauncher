package com.zeelauncher.core_data.usecase

import kotlinx.coroutines.flow.Flow

interface ObserveGameInForegroundUseCase {

    operator fun invoke(packageName: String): Flow<Boolean>
}
