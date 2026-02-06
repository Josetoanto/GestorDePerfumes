package com.example.gestordeperfumes.core.navigation

sealed class Screens(val route: String) {
    object Login : Screens("login")
    object Register : Screens("register")
    object Perfumes : Screens("perfumes")
}
