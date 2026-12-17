package org.mathieu.cleanrmapi.data.extensions

import org.mathieu.cleanrmapi.data.remote.responses.CharacterLocationResponse
import org.mathieu.cleanrmapi.data.repositories.tryOrNull

/**
 * Internal function that extracts the location's identifier from the end of its URL
 * (ex : "https://rickandmortyapi.com/api/location/3" : 3).
 *
 * @return The location identifier, or -1 if the URL is empty or doesn't end by a number.
 */
internal fun CharacterLocationResponse.extractId(): Int =
    tryOrNull { url.split("/").last().toInt() } ?: -1
