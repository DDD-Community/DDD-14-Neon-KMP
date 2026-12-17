package com.neon.app

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform