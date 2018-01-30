object PatternTest {
    @JvmStatic
    fun main(args: Array<String>) {
        var reads = 0
        val store = Store { reads++; it }
        check(ProtectedStore(store) { true }.read("A") == "A")
        check(runCatching { ProtectedStore(store) { false }.read("B") }.exceptionOrNull() is SecurityException)
        check(reads == 1)
        println("Tests passed")
    }
}
