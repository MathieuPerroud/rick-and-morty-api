package dev.xnative.cleanrmapi.episodes.api

import dev.xnative.cleanrmapi.episodes.data.episodesDataModule
import org.koin.core.module.Module

val episodesModules: List<Module>
    get() = listOf(
        episodesDataModule
    )
