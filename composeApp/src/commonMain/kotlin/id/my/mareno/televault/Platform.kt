package id.my.mareno.televault

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform