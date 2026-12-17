package org.mathieu.cleanrmapi.data.repositories

import org.mathieu.cleanrmapi.data.extensions.residentIds
import org.mathieu.cleanrmapi.data.extensions.toModel
import org.mathieu.cleanrmapi.data.extensions.toPreview
import org.mathieu.cleanrmapi.data.remote.CharacterApi
import org.mathieu.cleanrmapi.data.remote.LocationApi
import org.mathieu.cleanrmapi.domain.models.location.Location
import org.mathieu.cleanrmapi.domain.repositories.LocationRepository

/**
 * Remote-only implementation of [LocationRepository]: locations are read from the API every
 * time and are not stored in the local database.
 */
internal class LocationRepositoryImpl(
    private val locationApi: LocationApi,
    private val characterApi: CharacterApi
) : LocationRepository {

    /**
     * Retrieves a location and its residents.
     *
     * The function follows these steps:
     * 1. Fetches the location from the API.
     * 2. Extracts the ids of its residents from their urls.
     * 3. Fetches all the residents in a single request (skipped when there is none).
     * 4. Maps everything to the domain [Location].
     *
     * @param id The unique identifier of the location to retrieve.
     * @return The [Location] with the previews of its residents.
     * @throws Exception If the location cannot be found.
     */
    override suspend fun getLocation(id: Int): Location {
        val response = locationApi.getLocation(id) ?: throw Exception("Location not found.")

        val residentIds = response.residentIds()

        val residents = if (residentIds.isEmpty()) { //Some locations don't have residents so we return an empty list to avoid calling character/[]
            emptyList()
        } else {
            characterApi.getCharactersByIds(residentIds).map { it.toPreview() }
        }

        return response.toModel(residents = residents)
    }
}
