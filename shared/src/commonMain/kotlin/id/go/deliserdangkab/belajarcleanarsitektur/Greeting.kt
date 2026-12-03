package id.go.deliserdangkab.belajarcleanarsitektur

class Greeting {
    private val platform = getPlatform()

    fun greet(): String {
        return sayHello(platform.name)
    }
}
