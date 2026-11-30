package com.zeelauncher.core_data.usecase

import com.zeelauncher.core_model.input.ButtonLayout

interface SetButtonLayoutUseCase {

    suspend operator fun invoke(layout: ButtonLayout)
}
