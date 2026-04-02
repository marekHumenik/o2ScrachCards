package com.devtechlogix.notesapplication.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.devtechlogix.notesapplication.models.ScratchCard
import com.devtechlogix.notesapplication.repository.O2Repo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ScratchCardViewModel @Inject constructor(
    private val o2Repo: O2Repo
) : ViewModel() {

    val cards: StateFlow<List<ScratchCard>>
        get() = o2Repo.scratchCardsFlow

    fun onActivateClick(code: String) {
        viewModelScope.launch {
            o2Repo.getVersionResponseAndActivate(code)

        }
    }

    suspend fun onScratchClick(id: Int) {
        o2Repo.makeCardScratched(id)
    }

    fun addNewCard() {
        o2Repo.addNewCard()
    }

}
