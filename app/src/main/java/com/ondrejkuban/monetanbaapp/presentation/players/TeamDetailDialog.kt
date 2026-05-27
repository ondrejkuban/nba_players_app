package com.ondrejkuban.monetanbaapp.presentation.players

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import com.ondrejkuban.monetanbaapp.R
import com.ondrejkuban.monetanbaapp.domain.model.Team

@Composable
internal fun TeamDetailDialog(
    team: Team,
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
                Text(
                    text = team.fullName,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(12.dp))

                DetailRow(stringResource(R.string.detail_abbreviation), team.abbreviation.orUnknown(unknown))
                DetailRow(stringResource(R.string.detail_city), team.city.orUnknown(unknown))
                DetailRow(stringResource(R.string.detail_name), team.name.orUnknown(unknown))
                DetailRow(stringResource(R.string.detail_conference), team.conference.orUnknown(unknown))
                DetailRow(stringResource(R.string.detail_division), team.division.orUnknown(unknown))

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
