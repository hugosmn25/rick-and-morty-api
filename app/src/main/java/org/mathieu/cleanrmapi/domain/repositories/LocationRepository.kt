package org.mathieu.cleanrmapi.domain.repositories

import org.mathieu.cleanrmapi.domain.models.location.Location

/**
 * Entry point of the domain to read locations, whatever the data source behind it.
 */
interface LocationRepository {

    /**
     * Fetches a location and the previews of the characters living in it.
     *
     * @param id The unique identifier of the location.
     * @return The [Location] with its residents.
     * @throws Exception If the location cannot be found.
     */
    suspend fun getLocation(id: Int): Location
}
