package com.ondrejkuban.monetanbaapp.presentation.players

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.ondrejkuban.monetanbaapp.R
import com.ondrejkuban.monetanbaapp.domain.model.Player
import com.ondrejkuban.monetanbaapp.domain.model.Team

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
internal fun PlayerDetailDialog(
    player: Player,
    onTeamClick: (Team) -> Unit,
    onDismiss: () -> Unit
) {
    val unknown = stringResource(R.string.unknown)

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            shape = MaterialTheme.shapes.large
        ) {
            Column(
                modifier = Modifier
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                GlideImage(
                    model = R.drawable.person_icon,
                    contentDescription = stringResource(R.string.player_icon_content_description),
                    modifier = Modifier.size(50.dp)
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "${player.firstName} ${player.lastName}",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(12.dp))

                DetailRow(stringResource(R.string.detail_position), player.position.orUnknown(unknown))
                DetailRow(stringResource(R.string.detail_team), player.team?.fullName.orUnknown(unknown), onClick = {
                    player.team?.let(onTeamClick)
                })
                DetailRow(stringResource(R.string.detail_jersey), player.jerseyNumber?.toString() ?: unknown)
                DetailRow(stringResource(R.string.detail_height), player.heightInInches?.toString() ?: unknown)
                DetailRow(stringResource(R.string.detail_weight), player.weightInPounds?.toString() ?: unknown)
                DetailRow(stringResource(R.string.detail_college), player.college.orUnknown(unknown))
                DetailRow(stringResource(R.string.detail_country), player.country.orUnknown(unknown))
                DetailRow(stringResource(R.string.detail_draft_year), player.draftYear?.toString() ?: unknown)
                DetailRow(stringResource(R.string.detail_draft_round), player.draftRound?.toString() ?: unknown)
                DetailRow(stringResource(R.string.detail_draft_number), player.draftNumber?.toString() ?: unknown)

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(stringResource(R.string.action_close))
                }
            }
        }
    }
}
