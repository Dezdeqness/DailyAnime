package com.dezdeqness.feature.details.person.presentation.preview

import com.dezdeqness.feature.details.common.presentation.DetailsSection
import com.dezdeqness.feature.details.common.presentation.sections.BottomSpacerSection
import com.dezdeqness.feature.details.common.presentation.sections.BriefInfoSection
import com.dezdeqness.feature.details.common.presentation.sections.HeaderSection
import com.dezdeqness.feature.details.common.presentation.sections.TitleSection
import com.dezdeqness.feature.details.person.presentation.models.CreditItem
import com.dezdeqness.feature.details.person.presentation.models.PersonDetailsSection
import com.dezdeqness.foundation.ui.views.details.BriefInfoEntry

object PersonDetailsPreviewData {

    val briefInfo = listOf(
        BriefInfoEntry(title = "Роль", info = "Сэйю"),
        BriefInfoEntry(title = "Дата рождения", info = "26.06.1991"),
        BriefInfoEntry(title = "Японский", info = "花江 夏樹"),
    )

    val characters = listOf(
        CreditItem(id = 1L, title = "Тандзиро Камадо", subtitle = "Клинок, рассекающий демонов", imageUrl = ""),
        CreditItem(id = 2L, title = "Кэн Канэки", subtitle = "Токийский гуль", imageUrl = ""),
        CreditItem(id = 3L, title = "Косэй Арима", subtitle = "Твоя апрельская ложь", imageUrl = ""),
    )

    val works = listOf(
        CreditItem(id = 1L, title = "Унесённые призраками", subtitle = "Режиссёр, Сценарий", imageUrl = ""),
        CreditItem(
            id = 2L,
            title = "Навсикая из Долины ветров",
            subtitle = "Манга • Сюжет и иллюстрации",
            imageUrl = "",
            isClickable = false,
        ),
        CreditItem(id = 3L, title = "Порко Россо", subtitle = "Режиссёр", imageUrl = ""),
    )

    val sections: List<DetailsSection> = listOf(
        HeaderSection(imageUrl = ""),
        TitleSection(text = "Natsuki Hanae"),
        BriefInfoSection(items = briefInfo),
        PersonDetailsSection.Characters(items = characters),
        PersonDetailsSection.Works(items = works),
        BottomSpacerSection,
    )
}
