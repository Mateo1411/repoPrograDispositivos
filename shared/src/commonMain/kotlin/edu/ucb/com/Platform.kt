package edu.ucb.com

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform