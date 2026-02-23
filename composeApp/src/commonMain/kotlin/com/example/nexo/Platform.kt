package com.example.nexo

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform