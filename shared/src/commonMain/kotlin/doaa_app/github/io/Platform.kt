package doaa_app.github.io

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
