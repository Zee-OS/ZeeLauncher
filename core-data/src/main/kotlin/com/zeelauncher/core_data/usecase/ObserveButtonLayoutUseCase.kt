package com.zeelauncher.core_data.usecase

import com.zeelauncher.core_model.input.ButtonLayout
import kotlinx.coroutines.flow.Flow

interface ObserveButtonLayoutUseCase {

    operator fun invoke(): Flow<ButtonLayout>
}
