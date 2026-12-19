package net.yasseee.compose

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
