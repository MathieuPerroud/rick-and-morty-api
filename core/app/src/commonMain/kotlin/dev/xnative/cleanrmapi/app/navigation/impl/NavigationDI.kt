package dev.xnative.cleanrmapi.app.navigation.impl

import dev.xnative.cleanrmapi.episodes.navigation.EpisodesGraph
import dev.xnative.cleanrmapi.episodes.presentation.navigation.EpisodesNavigation
import org.koin.dsl.module
import dev.xnative.cleanrmapi.episodes.navigation.EpisodesNavigation as LegacyEpisodesNavigation

/**
 * Binds the children's navigation contracts to their scope implementations. Loaded and
 * unloaded with the router it resolves, so a binding never outlives the back stack.
 */
internal val navigationModule = module {
    factory<EpisodesNavigation> { EpisodesNavigationImpl(router = get()) }
    factory<LegacyEpisodesNavigation> { EpisodesNavigationImpl(router = get()) }
    single<EpisodesGraph> { EpisodesGraphImpl() }
}
