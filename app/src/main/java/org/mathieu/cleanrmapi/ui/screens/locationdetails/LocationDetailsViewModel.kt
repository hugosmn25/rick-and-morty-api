package org.mathieu.cleanrmapi.ui.screens.locationdetails

import android.app.Application
import org.koin.core.component.inject
import org.mathieu.cleanrmapi.domain.models.character.CharacterPreview
import org.mathieu.cleanrmapi.domain.repositories.LocationRepository
import org.mathieu.cleanrmapi.presentation.navigation.LocationDetailsNavigation
import org.mathieu.cleanrmapi.ui.core.ViewModel

/** Event channel of the location details screen; no one-shot event is needed yet. */
sealed interface UiEvent

/**
 * View model of the location details screen: loads a location with its residents and exposes
 * them as a [LocationDetailsState].
 */
class LocationDetailsViewModel(application: Application) :
    ViewModel<LocationDetailsState, UiEvent>(LocationDetailsState(), application) {

    private val locationRepository: LocationRepository by inject()

    private val locationDetailsNavigation: LocationDetailsNavigation by inject()

    /**
     * Loads the location to display.
     *
     * @param locationId The identifier of the location received through navigation.
     */
    fun init(locationId: Int) {

        fetchData(
            source = { locationRepository.getLocation(id = locationId) }
        ) {

            onSuccess {
                updateState {
                    copy(
                        name = it.name,
                        type = it.type,
                        dimension = it.dimension,
                        residents = it.residents,
                        error = null
                    )
                }
            }

            onFailure {
                updateState { copy(error = it.toString()) }
            }

            updateState { copy(isLoading = false) }
        }
    }

    /** Back button pressed: closes this screen through the navigation intention. */
    fun onBackClicked() {
        locationDetailsNavigation.goBack()
    }
}

/**
 * State of the location details screen.
 *
 * @property isLoading True until the location has been loaded.
 * @property name Name of the location.
 * @property type Type of the location.
 * @property dimension Dimension the location belongs to.
 * @property residents Previews of the characters living in this location.
 * @property error Message of the loading error, null when everything went fine.
 */
data class LocationDetailsState(
    val isLoading: Boolean = true,
    val name: String = "",
    val type: String = "",
    val dimension: String = "",
    val residents: List<CharacterPreview> = emptyList(),
    val error: String? = null
)
