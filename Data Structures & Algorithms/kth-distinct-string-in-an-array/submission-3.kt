class Solution {
    fun kthDistinct(arr: Array<String>, k: Int): String {
        val map = mutableMapOf<String, Int>()
        for (str in arr) {
            map[str] = (map[str] ?: 0) + 1
        }

        var counter = k

        for (str in arr) {
            if (map[str] == 1) {
                counter -= 1
                if (counter == 0) {
                    return str
                }
            }
        }

        return ""
    }
}