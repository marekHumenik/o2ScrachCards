package com.devtechlogix.notesapplication

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.devtechlogix.notesapplication.models.ScratchCard
import com.devtechlogix.notesapplication.viewmodels.ScratchCardViewModel

private const val SCRATCH_CARDS = "Scratch cards list"

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShowScratchCardsList(
    navToDetail: (data: ScratchCard) -> Unit
) {

    val scratchCardViewModel: ScratchCardViewModel = hiltViewModel()
    val scratchCards by scratchCardViewModel.cards.collectAsStateWithLifecycle()

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    // Tu zavoláš funkciu vo ViewModeli na pridanie novej karty
                    scratchCardViewModel.addNewCard()
                },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Card")
            }
        }
    ) { paddingValues ->
        // paddingValues zabezpečí, aby obsah nebol prekrytý systémovými lištami alebo FAB-om
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            if (scratchCards.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center, content = {
                        Text(text = "Loading...", style = MaterialTheme.typography.titleLarge)
                    }
                )
            } else {
                Column(modifier = Modifier.fillMaxSize()) {
                    Text(
                        modifier = Modifier
                            .padding(8.dp)
                            .fillMaxWidth(1f),
                        text = SCRATCH_CARDS,
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        contentPadding = PaddingValues(
                            start = 16.dp,
                            end = 16.dp,
                            top = 16.dp,
                            bottom = 80.dp // Extra padding naspodku, aby posledné karty nezakryl FAB
                        ),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        items(
                            count = scratchCards.size,
                            key = { index -> scratchCards[index].idx }
                        ) {
                            ScratchCardItem(
                                scratchCard = scratchCards[it],
                                onClick = navToDetail
                            )
                        }
                    }
                }
            }
        }
    }
}


