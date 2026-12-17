package org.mathieu.cleanrmapi.ui.core.composables

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/**
 * Card showing the name and the type of a location.
 *
 * It only receives plain values and a click callback, so it knows nothing about view models or
 * domain models and can be reused on any screen (character details, location details...).
 *
 * @param name Name of the location (e.g. "Citadel of Ricks").
 * @param type Type of the location (e.g. "Space station").
 * @param modifier Modifier applied to the card.
 * @param onClick Called when the card is clicked; does nothing by default.
 */
@Composable
fun LocationCard(
    name: String,
    type: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = { }
) = Card(
    modifier = modifier.fillMaxWidth(),
    onClick = onClick
) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            text = name,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = type,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Preview
@Composable
private fun LocationCardPreview() = PreviewContent {
    LocationCard(name = "Citadel of Ricks", type = "Space station")
}
