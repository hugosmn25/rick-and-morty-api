package org.mathieu.cleanrmapi.ui.screens.locationdetails

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.SubcomposeAsyncImage
import org.mathieu.cleanrmapi.domain.models.character.CharacterPreview
import org.mathieu.cleanrmapi.ui.core.composables.LocationCard
import org.mathieu.cleanrmapi.ui.core.composables.PreviewContent
import org.mathieu.cleanrmapi.ui.core.theme.Purple40
import org.mathieu.cleanrmapi.ui.navigation.NavScreen

private typealias UIState = LocationDetailsState

/**
 * Location details as a navigation key: the location id travels in the constructor and the
 * screen renders itself through [MainComponent].
 *
 * @property locationId The identifier of the location to display.
 */
data class LocationDetailsScreen(val locationId: Int) : NavScreen {

    /** Binds the screen to its view model and loads the location once per id. */
    @Composable
    override fun MainComponent(modifier: Modifier) {
        val viewModel: LocationDetailsViewModel = viewModel()
        val state by viewModel.state.collectAsState()

        LaunchedEffect(locationId) {
            viewModel.init(locationId = locationId)
        }

        LocationDetailsContent(
            modifier = modifier,
            state = state,
            onClickBack = viewModel::onBackClicked
        )
    }
}

/**
 * Stateless content of the location details screen: a top bar, the [LocationCard] and the list
 * of residents. Shows a loader while loading and the error message if the loading failed.
 *
 * @param state What to display.
 * @param onClickBack Called when the back arrow is clicked.
 */
@Composable
private fun LocationDetailsContent(
    modifier: Modifier = Modifier,
    state: UIState = UIState(),
    onClickBack: () -> Unit = { }
) = Scaffold(
    modifier = modifier,
    topBar = { LocationDetailsTopBar(title = state.name, onClickBack = onClickBack) }
) { paddingValues ->

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues),
        contentAlignment = Alignment.Center
    ) {
        when {
            state.isLoading -> CircularProgressIndicator(color = Purple40)

            state.error != null -> Text(
                modifier = Modifier.padding(16.dp),
                text = state.error,
                textAlign = TextAlign.Center,
                color = Purple40,
                fontSize = 20.sp
            )

            else -> LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    LocationCard(name = state.name, type = state.type)
                }

                item {
                    Text(
                        modifier = Modifier.padding(top = 16.dp),
                        text = "Residents (${state.residents.size})",
                        style = MaterialTheme.typography.titleMedium
                    )
                }

                items(items = state.residents, key = { it.id }) { resident ->
                    ResidentRow(resident = resident)
                }
            }
        }
    }
}

/**
 * Top bar of the location details screen, with a back arrow and the name of the location.
 *
 * @param title Text displayed next to the back arrow.
 * @param onClickBack Called when the back arrow is clicked.
 */
@Composable
private fun LocationDetailsTopBar(
    title: String,
    onClickBack: () -> Unit
) = Row(
    modifier = Modifier
        .background(Purple40)
        .fillMaxWidth(),
    verticalAlignment = Alignment.CenterVertically
) {
    Image(
        modifier = Modifier
            .padding(16.dp)
            .clickable(onClick = onClickBack),
        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
        contentDescription = "Back",
        colorFilter = ColorFilter.tint(Color.White)
    )

    Text(
        text = title,
        color = Color.White,
        fontSize = 16.sp,
        fontWeight = FontWeight.Medium
    )
}

/**
 * One line of the residents list: the avatar and the name of a character.
 *
 * @param resident The character to display.
 */
@Composable
private fun ResidentRow(resident: CharacterPreview) = Row(
    modifier = Modifier
        .shadow(3.dp)
        .background(Color.White)
        .fillMaxWidth()
        .padding(horizontal = 16.dp, vertical = 12.dp),
    verticalAlignment = Alignment.CenterVertically
) {
    SubcomposeAsyncImage(
        modifier = Modifier
            .size(44.dp)
            .clip(CircleShape),
        model = resident.avatarUrl,
        contentDescription = null
    )

    Spacer(modifier = Modifier.width(12.dp))

    Text(text = resident.name)
}

@Preview
@Composable
private fun LocationDetailsPreview() = PreviewContent {
    LocationDetailsContent(
        state = UIState(
            isLoading = false,
            name = "Citadel of Ricks",
            type = "Space station",
            dimension = "unknown",
            residents = listOf(
                CharacterPreview(id = 1, name = "Rick Sanchez", avatarUrl = ""),
                CharacterPreview(id = 2, name = "Morty Smith", avatarUrl = "")
            )
        )
    )
}
