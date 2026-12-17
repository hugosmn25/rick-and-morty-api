package org.mathieu.cleanrmapi.data.extensions

import org.mathieu.cleanrmapi.data.remote.responses.LocationResponse
import org.mathieu.cleanrmapi.domain.models.character.CharacterPreview
import org.mathieu.cleanrmapi.domain.models.location.Location

/**
 * Extracts the ids of the residents of this location from their urls
 * (e.g. "https://rickandmortyapi.com/api/character/38" gives 38).
 *
 * @return The ids of the residents; urls that do not end with a number are skipped.
 */
internal fun LocationResponse.residentIds(): List<Int> =
    residents.mapNotNull { url -> url.split("/").last().toIntOrNull() }
    //We take the last part of the URL and try to convert it into a number with the function toIntOrNull(). If it fails, we get `null`...
    // and `mapNotNull` removes these `null` from the list instead of making the app crash.

/**
 * Maps the wire DTO [LocationResponse] to the domain [Location].
 *
 * The DTO only holds the urls of its residents, so their previews are fetched separately and
 * given here.
 *
 * @param residents Previews of the characters living in this location.
 */
internal fun LocationResponse.toModel(residents: List<CharacterPreview>) = Location(
    id = id,
    name = name,
    type = type,
    dimension = dimension,
    residents = residents
)
