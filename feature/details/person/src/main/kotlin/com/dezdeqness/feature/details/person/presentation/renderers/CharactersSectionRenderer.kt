package com.dezdeqness.feature.details.person.presentation.renderers

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.dezdeqness.feature.details.common.presentation.DetailsSectionRenderer
import com.dezdeqness.feature.details.person.R
import com.dezdeqness.feature.details.person.presentation.PersonDetailsUiEvent
import com.dezdeqness.feature.details.person.presentation.composables.CreditsSection
import com.dezdeqness.feature.details.person.presentation.models.PersonDetailsSection

object CharactersSectionRenderer : DetailsSectionRenderer<PersonDetailsSection.Characters, PersonDetailsUiEvent> {
    override val rendererType: String = PersonDetailsSection.Characters.TYPE

    @Composable
    override fun Render(section: PersonDetailsSection.Characters, onEvent: (PersonDetailsUiEvent) -> Unit) {
        CreditsSection(
            title = stringResource(R.string.person_details_section_characters),
            items = section.items,
            onItemClick = { onEvent(PersonDetailsUiEvent.CharacterClicked(it)) },
        )
    }
}
