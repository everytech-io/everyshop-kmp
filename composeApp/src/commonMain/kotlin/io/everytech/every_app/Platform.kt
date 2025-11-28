package io.everytech.every_app

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform