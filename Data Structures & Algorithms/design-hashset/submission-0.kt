class MyHashSet() {
    var list = mutableSetOf<Int>()

    fun add(key: Int) {
        list.add(key)
    }

    fun remove(key: Int) {
        if (contains(key)) list.remove(key)
    }

    fun contains(key: Int): Boolean {
        if (key in list) {
            return true
        }
        return false
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * var obj = MyHashSet()
 * obj.add(key)
 * obj.remove(key)
 * var param_3 = obj.contains(key)
 */
