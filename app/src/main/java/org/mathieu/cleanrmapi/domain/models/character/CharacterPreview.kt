package org.mathieu.cleanrmapi.domain.models.character

/**
 * Lightweight version of [Character], used wherever a list only needs to show who a character
 * is (e.g. the residents of a [org.mathieu.cleanrmapi.domain.models.location.Location]).
 *
 * @property id Identifier of the character, used to open its details.
 * @property name Display name of the character.
 * @property avatarUrl URL of the character's avatar image.
 */
data class CharacterPreview(
    val id: Int,
    val name: String,
    val avatarUrl: String
)