package dev.xnative.cleanrmapi.episodes.presentation.navigation

/**
 * Navigation behaviours the Episodes feature asks for. The parent scope decides how the
 * back stack changes for each of them, so no destination or stack vocabulary appears here.
 */
interface EpisodesNavigation {

    fun openCharacterDetails(characterId: Int)

    fun closeEpisodeDetails()

}
