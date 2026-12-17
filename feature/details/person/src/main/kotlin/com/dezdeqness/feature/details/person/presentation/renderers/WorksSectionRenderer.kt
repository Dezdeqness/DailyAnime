package com.dezdeqness.feature.details.person.presentation.renderers

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.dezdeqness.feature.details.common.presentation.DetailsSectionRenderer
import com.dezdeqness.feature.details.person.R
import com.dezdeqness.feature.details.person.presentation.PersonDetailsUiEvent
import com.dezdeqness.feature.details.person.presentation.composables.CreditsSection
import com.dezdeqness.feature.details.person.presentation.models.PersonDetailsSection

object WorksSectionRenderer : DetailsSectionRenderer<PersonDetailsSection.Works, PersonDetailsUiEvent> {
    override val rendererType: String = PersonDetailsSection.Works.TYPE

    @Composable
    override fun Render(section: PersonDetailsSection.Works, onEvent: (PersonDetailsUiEvent) -> Unit) {
        CreditsSection(
            title = stringResource(R.string.person_details_section_works),
            items = section.items,
            onItemClick = { onEvent(PersonDetailsUiEvent.AnimeClicked(it)) },
        )
    }
}
