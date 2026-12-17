package com.dezdeqness.feature.details.person.presentation

import com.dezdeqness.feature.details.common.presentation.DetailsBaseUiEvent
import com.dezdeqness.feature.details.common.presentation.store.BaseDetailsEvent
import com.dezdeqness.feature.details.person.presentation.store.PersonDetailsNamespace
import org.junit.Test
import org.junit.jupiter.api.Assertions.assertEquals

class PersonDetailsEventTranslatorTest {

    private val translator = PersonDetailsEventTranslator()

    @Test
    fun `WHEN Base SharePressed SHOULD translate to Base SharePressed event`() {
        val event = translator.translate(PersonDetailsUiEvent.Base(DetailsBaseUiEvent.SharePressed))
        assertEquals(PersonDetailsNamespace.Event.Base(BaseDetailsEvent.SharePressed), event)
    }

    @Test
    fun `WHEN Base RetryClicked SHOULD translate to Base RetryClicked event`() {
        val event = translator.translate(PersonDetailsUiEvent.Base(DetailsBaseUiEvent.RetryClicked))
        assertEquals(PersonDetailsNamespace.Event.Base(BaseDetailsEvent.RetryClicked), event)
    }

    @Test
    fun `WHEN credit is clicked SHOULD translate to the matching event`() {
        assertEquals(
            PersonDetailsNamespace.Event.CharacterClicked(1L),
            translator.translate(PersonDetailsUiEvent.CharacterClicked(1L)),
        )
        assertEquals(
            PersonDetailsNamespace.Event.AnimeClicked(2L),
            translator.translate(PersonDetailsUiEvent.AnimeClicked(2L)),
        )
    }
}
