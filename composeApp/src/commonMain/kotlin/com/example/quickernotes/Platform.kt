package com.example.quickernotes

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform