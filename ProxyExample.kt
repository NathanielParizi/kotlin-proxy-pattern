fun interface Store { fun read(id: String): String }

class ProtectedStore(private val store: Store, private val permitted: () -> Boolean) : Store {
    override fun read(id: String): String {
        if (!permitted()) throw SecurityException("Read denied")
        return store.read(id)
    }
}

fun main() {
    val store = ProtectedStore(Store { "Document $it" }) { true }
    println(store.read("A"))
}
