package com.devtechlogix.notesapplication.repository

import com.devtechlogix.notesapplication.api.APIService
import com.devtechlogix.notesapplication.models.ScratchCard
import com.devtechlogix.notesapplication.models.VersionResponse
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

private const val ANDROID_VAL_ACTIVATED = 277028

private const val defautText = "This is a default scratch card"
private const val scratchedText = "This is a scratched card"
private const val activatedText = "This is activated card"


@Singleton
class O2Repo @Inject constructor(private val apiService: APIService) {

    private val _scratchCard = MutableStateFlow<List<ScratchCard>>(
        listOf(
            ScratchCard(
                idx = 0,
                uuid = null,
                description = defautText,
                versionCodeActivation = false
            ),
            ScratchCard(
                idx = 1,
                uuid = null,
                description = defautText,
                versionCodeActivation = false
            ),

        )
    )

    val scratchCardsFlow: StateFlow<List<ScratchCard>>
        get() = _scratchCard.asStateFlow()

    /**
     * Vykoná "ťažkú" operáciu zoškrabania karty.
     */
    suspend fun makeCardScratched(idx: Int) {
        delay(2000)

        _scratchCard.update { currentList ->
            currentList.map { card ->
                if (card.idx == idx) {
                    card.copy(uuid = UUID.randomUUID(), description = scratchedText)
                } else {
                    card
                }
            }
        }
    }


    suspend fun getVersionResponseAndActivate(code: String) {
        val response = apiService.getVersion(code)
        if (response.isSuccessful) {
            val body = response.body()

            if (body != null) {
                val androidVersion = body.android.toIntOrNull() ?: 0

                if (androidVersion > ANDROID_VAL_ACTIVATED) {
                    // AKTUALIZÁCIA: Aktivujeme iba kartu, ktorej uuid == code
                    _scratchCard.update { currentList ->
                        currentList.map { card ->
                            // Porovnáme uuid karty s prichádzajúcim kódom
                            if (card.uuid?.toString() == code) {
                                card.copy(versionCodeActivation = true, description = activatedText)
                            } else {
                                card
                            }
                        }
                    }
                }
            }
        }
    }

    fun addNewCard() {
        _scratchCard.update { currentList ->
            val nextIdx = (currentList.maxOfOrNull { it.idx } ?: -1) + 1
            currentList + ScratchCard(
                idx = nextIdx,
                uuid = null,
                description = defautText,
                versionCodeActivation = false
            )
        }
    }

}
