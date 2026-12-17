package org.mathieu.cleanrmapi.data.extensions

import org.mathieu.cleanrmapi.data.remote.responses.CharacterLocationResponse
import org.mathieu.cleanrmapi.data.repositories.tryOrNull

internal fun CharacterLocationResponse.extractId(): Int =
    tryOrNull { url.split("/").last().toInt() } ?: -1
