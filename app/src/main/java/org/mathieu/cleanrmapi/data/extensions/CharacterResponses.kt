package org.mathieu.cleanrmapi.data.extensions

import org.mathieu.cleanrmapi.data.remote.responses.CharacterResponse
import org.mathieu.cleanrmapi.domain.models.character.CharacterPreview

/**
 * Maps the wire DTO [CharacterResponse] to a [CharacterPreview], keeping only what a list of
 * characters needs to display: its id, name and avatar.
 */
internal fun CharacterResponse.toPreview() = CharacterPreview(
    id = id,
    name = name,
    avatarUrl = image
)
