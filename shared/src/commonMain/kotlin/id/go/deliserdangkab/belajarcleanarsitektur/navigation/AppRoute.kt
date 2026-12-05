package id.go.deliserdangkab.belajarcleanarsitektur.navigation

sealed interface AppRoute {
    data object Home : AppRoute
    data object Posts : AppRoute
    data object Users : AppRoute
}
