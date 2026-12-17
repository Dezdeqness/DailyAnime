package com.dezdeqness.feature.details.person.presentation

import com.dezdeqness.feature.details.common.presentation.DetailsRenderManager
import com.dezdeqness.feature.details.common.presentation.renderers.BottomSpacerSectionRenderer
import com.dezdeqness.feature.details.common.presentation.renderers.BriefInfoSectionRenderer
import com.dezdeqness.feature.details.common.presentation.renderers.HeaderSectionRenderer
import com.dezdeqness.feature.details.common.presentation.renderers.TitleSectionRenderer
import com.dezdeqness.feature.details.person.presentation.renderers.CharactersSectionRenderer
import com.dezdeqness.feature.details.person.presentation.renderers.WorksSectionRenderer

fun personDetailsRenderManager() = DetailsRenderManager<PersonDetailsUiEvent>(
    renderers = listOf(
        HeaderSectionRenderer,
        TitleSectionRenderer,
        BriefInfoSectionRenderer,
        CharactersSectionRenderer,
        WorksSectionRenderer,
        BottomSpacerSectionRenderer,
    ),
)
