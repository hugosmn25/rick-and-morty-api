package org.mathieu.cleanrmapi.domain.models.location

/**
 * Lightweight version of [Location], embedded in a [org.mathieu.cleanrmapi.domain.models.character.Character]
 * to describe where it was last seen without loading the location's residents.
 *
 * @property id Identifier of the location, or -1 when the API does not know it.
 * @property name Display name of the location (e.g. "Citadel of Ricks").
 * @property type Kind of place (e.g. "Planet", "Space station").
 * @property dimension Dimension the location belongs to (e.g. "Dimension C-137").
 */
data class LocationPreview(
    val id: Int,
    val name: String,
    val type: String,
    val dimension: String,
)

