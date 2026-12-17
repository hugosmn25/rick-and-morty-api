package org.mathieu.cleanrmapi.ui.screens.characterdetails

import android.app.Application
import org.koin.core.component.inject
import org.mathieu.cleanrmapi.domain.repositories.CharacterRepository
import org.mathieu.cleanrmapi.presentation.navigation.CharacterDetailsNavigation
import org.mathieu.cleanrmapi.ui.core.ViewModel
import org.mathieu.cleanrmapi.ui.core.managers.VibrationManager


/**
 * Event channel of the details screen.
 *
 * No navigation-only event exists any more: closing the screen after a failed load is folded
 * into the view model, which calls the navigation intention directly.
 */
sealed interface UiEvent

class CharacterDetailsViewModel(application: Application) : ViewModel<CharacterDetailsState, UiEvent>(CharacterDetailsState(), application) {

    private val characterRepository: CharacterRepository by inject()

    private val characterDetailsNavigation: CharacterDetailsNavigation by inject()

    private val vibrationManager: VibrationManager by inject()

    fun init(characterId: Int) {

        fetchData(
            source = { characterRepository.getCharacter(id = characterId) }
        ) {

            onSuccess {
                updateState {
                    copy(
                        avatarUrl = it.avatarUrl,
                        name = it.name,
                        locationId = it.location.id,
                        locationName = it.location.name,
                        locationType = it.location.type,
                        error = null
                    )
                }
            }

            onFailure {
                updateState { copy(error = it.toString()) }
                characterDetailsNavigation.goBack()
            }

            updateState { copy(isLoading = false) }
        }
    }

    /** Back button pressed: closes this screen through the navigation intention. */
    fun onBackClicked() {
        characterDetailsNavigation.goBack()
    }

    /**
     * Location card clicked: makes the device vibrate, then opens the details of the character's
     * location. Does nothing when the location is unknown (id -1).
     */
    fun onLocationClicked() {
        val locationId = state.value.locationId
        if (locationId == -1) return // -1 means that character's location is unknown so we don't vibrate and we don't open a screen (that avoids an error)

        vibrationManager.vibrate()
        characterDetailsNavigation.showLocationDetails(locationId = locationId)
    }

}


/**
 * State of the character details screen.
 *
 * The location is kept as plain fields rather than a domain object, so the screen only depends
 * on what it displays.
 *
 * @property isLoading True until the character has been loaded.
 * @property avatarUrl URL of the character's avatar.
 * @property name Name of the character.
 * @property locationId Id of the character's location, -1 when it is unknown.
 * @property locationName Name of the character's location.
 * @property locationType Type of the character's location.
 * @property error Message of the loading error, null when everything went fine.
 */
data class CharacterDetailsState(
    val isLoading: Boolean = true,
    val avatarUrl: String = "",
    val name: String = "",
    val locationId: Int = -1,
    val locationName: String = "",
    val locationType: String = "",
    val error: String? = null
)
