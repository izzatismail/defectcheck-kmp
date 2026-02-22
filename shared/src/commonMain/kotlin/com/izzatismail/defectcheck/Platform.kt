package com.izzatismail.defectcheck

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform