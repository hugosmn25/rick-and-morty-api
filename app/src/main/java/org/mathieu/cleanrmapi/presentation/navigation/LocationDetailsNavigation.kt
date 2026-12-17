package org.mathieu.cleanrmapi.presentation.navigation

/**
 * Navigation intentions of the location-details feature.
 *
 * Implemented by the scope in `ui.navigation.impl`, so the view model never sees the router.
 */
interface LocationDetailsNavigation {

    /** Closes the location details screen and goes back to the previous one. */
    fun goBack()
}
