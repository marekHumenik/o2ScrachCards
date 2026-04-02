package com.devtechlogix.notesapplication

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.devtechlogix.notesapplication.models.ScratchCard

@Composable
fun ScratchCardItem(scratchCard: ScratchCard, onClick: ((data: ScratchCard) -> Unit)? = null) {
    Card(
        elevation = CardDefaults.cardElevation(
            defaultElevation = 10.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = if (scratchCard.versionCodeActivation) {
                androidx.compose.ui.graphics.Color.Green
            } else if (scratchCard.uuid != null) {
                androidx.compose.ui.graphics.Color.Red
            } else {
                MaterialTheme.colorScheme.surface // pôvodná farba
            }
        ),
        modifier = Modifier
            .fillMaxWidth(1f)
            .padding(4.dp)
        //            .clickable {
        //                onClick(scratchCard)
        //            }
    ) {
        Column(
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .defaultMinSize(minHeight = 68.dp), // Height roughly equal to 3 lines of text
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = scratchCard.uuid?.toString() ?: "++hidden++",
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    color = if (scratchCard.versionCodeActivation || scratchCard.uuid != null)
                        androidx.compose.ui.graphics.Color.White
                    else
                        androidx.compose.ui.graphics.Color.Unspecified
                )
            }

            Spacer(modifier = Modifier.padding(4.dp))

            Text(
                modifier = Modifier.fillMaxWidth(),
                text = "${scratchCard.description} ${scratchCard.idx}",
                textAlign = TextAlign.Center,
                color = if (scratchCard.versionCodeActivation || scratchCard.uuid != null)
                    androidx.compose.ui.graphics.Color.White
                else
                    androidx.compose.ui.graphics.Color.Unspecified
            )

            if (onClick != null) {
                Spacer(modifier = Modifier.padding(4.dp))

                Button(
                    onClick = { onClick(scratchCard) },
                    enabled = scratchCard.uuid == null,
                    modifier = Modifier
                        .fillMaxWidth(1f)
                ) {
                    Text(text = PAGES.SCRATCH.name)
                }

                Button(
                    onClick = { onClick(scratchCard) },
                    enabled = !scratchCard.versionCodeActivation,
                    modifier = Modifier
                        .fillMaxWidth(1f)
                ) {
                    Text(text = PAGES.ACTIVATION.name)
                }
            }
        }
    }
}

