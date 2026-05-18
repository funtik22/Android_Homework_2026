package com.aomikhailov.newsapp.presentation.navgraph

sealed class Route(
    val route: String
){
    object OnBoardingScreen : Route(route = "onBoardingScreen")

    object AppStartNavigation: Route(route = "appStartNavigation")
    object NewsNavigation: Route(route = "newsNavigation")
    object NewsNavigationScreen: Route(route = "newsNavigationScreen")

}