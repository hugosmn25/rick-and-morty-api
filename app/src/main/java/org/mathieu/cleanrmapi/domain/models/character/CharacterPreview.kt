package org.mathieu.cleanrmapi.domain.models.character

/**
 * Represents the display of a character
 *
 * @property id The character's id.
 * @property name The character's name.
 * @property avatarUrl The character's image URL .
 */

data class CharacterPreview(
    val id: Int,
    val name: String,
    val avatarUrl: String
)