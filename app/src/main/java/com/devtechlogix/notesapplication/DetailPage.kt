package com.devtechlogix.notesapplication

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.devtechlogix.notesapplication.models.ScratchCard
import com.devtechlogix.notesapplication.viewmodels.ScratchCardViewModel
import kotlinx.coroutines.launch

@Composable
fun ShowDetailPage(
    card: ScratchCard,
    navController: NavController,
    navAfterClick: (data: ScratchCard) -> Unit,
) {
    val scratchCardViewModel: ScratchCardViewModel = hiltViewModel()
    val scope = rememberCoroutineScope()

    var isLoadingScratchedInfo by remember { mutableStateOf(false) }

    BackHandler {
        navController.popBackStack()
    }
    Column {
        Text(
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth(1f),
            text = if (card.uuid == null) "Scratch page" else "Activation Page",
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Box(
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth(1f)
        ) {
            ScratchCardItem(card)
        }

        Button(
            onClick = {
                if (card.uuid == null) {
                    scope.launch {
                        isLoadingScratchedInfo = true
                        try {
                            scratchCardViewModel.onScratchClick(card.idx)
                            navAfterClick(card)
                        } finally {
                            isLoadingScratchedInfo = false
                        }
                    }
                } else {
                    scratchCardViewModel.onActivateClick(card.uuid.toString())
                    navAfterClick(card)
                }
            },
            modifier = Modifier
                .fillMaxWidth(1f)
                .padding(16.dp) // Gap from the edges
        ) {
            if (isLoadingScratchedInfo) {
                androidx.compose.material3.CircularProgressIndicator(
                    modifier = Modifier.size(24.dp),
                    color = MaterialTheme.colorScheme.onPrimary,
                    strokeWidth = 2.dp
                )
            } else {
                Text(text = if (card.uuid == null) PAGES.SCRATCH.name else PAGES.ACTIVATION.name)
            }
        }
    }
}
