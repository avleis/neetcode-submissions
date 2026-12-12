class Solution {
    fun sortPeople(names: Array<String>, heights: IntArray): Array<String> {
        val map = hashMapOf<Int, String>()
        for (i in names.indices) {
            map[heights[i]] = names[i]
        }
        return map.toList()
            .sortedByDescending { (height, _) -> height }
            .map { (_, name) -> name }
            .toTypedArray()
    }
}
