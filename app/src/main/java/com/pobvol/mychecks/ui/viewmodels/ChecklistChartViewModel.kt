/*
 *  Copyright © Volker Pobloth, pobvol Software Services. Developed with Google Android Studio and Gemini
 */

package com.pobvol.mychecks.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.pobvol.mychecks.ui.screens.ChartTimeMode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ChecklistChartViewModel : ViewModel() {

    private val _chartTimeMode = MutableStateFlow(ChartTimeMode.ALL)
    val chartTimeMode: StateFlow<ChartTimeMode> = _chartTimeMode.asStateFlow()

    fun setChartTimeMode(mode: ChartTimeMode) {
        _chartTimeMode.value = mode
    }

    class Factory : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return ChecklistChartViewModel() as T
        }
    }
}
