package id.go.deliserdangkab.belajarcleanarsitektur

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
