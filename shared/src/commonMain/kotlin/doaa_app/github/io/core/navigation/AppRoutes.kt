package doaa_app.github.io.core.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface AppRoute {

    // Main destinations
    @Serializable
    data object Home : AppRoute

    @Serializable
    data object Favorites : AppRoute

    @Serializable
    data object History : AppRoute

    @Serializable
    data object Settings : AppRoute

    // Nested destinations
    @Serializable
    data class Category(
        val type: String
    ) : AppRoute

    @Serializable
    data class ContentDetail(
        val type: String,
        val id: String,
        val title: String
    ) : AppRoute
}