package dev.xnative.cleanrmapi.app.navigation.impl

import dev.xnative.cleanrmapi.characters.presentation.screens.characterdetails.CharacterDetailsScreen
import dev.xnative.cleanrmapi.episodes.presentation.navigation.EpisodesNavigation
import dev.xnative.cleanrmapi.episodes.presentation.screens.EpisodeDetailsScreen
import dev.xnative.cleanrmapi.navigation.Router
import dev.xnative.cleanrmapi.episodes.navigation.EpisodesNavigation as LegacyEpisodesNavigation

/**
 * Decides how the app back stack changes for each Episodes navigation intention.
 */
internal class EpisodesNavigationImpl(
    private val router: Router
) : EpisodesNavigation,
    // Legacy contract kept implemented here because :features:characters:presentation is still
    // its only caller; it drops when characters declares its own intentions.
    LegacyEpisodesNavigation {

    override fun openCharacterDetails(characterId: Int) {
        router.navigateTo(CharacterDetailsScreen(characterId))
    }

    override fun closeEpisodeDetails() {
        router.navigateBack()
    }

    override fun navigateToEpisodeDetails(episodeId: Int) {
        router.navigateTo(EpisodeDetailsScreen(episodeId))
    }

}
