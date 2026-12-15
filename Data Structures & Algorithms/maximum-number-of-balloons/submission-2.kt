class Solution {
    fun maxNumberOfBalloons(text: String): Int {
        val map = mutableMapOf<Char, Int>()
        val target = "balloon"
        var result = 0

        for (char in text) {
            map[char] = (map[char] ?: 0) + 1
        }

        while (0 !in map.values) {
            for (char in target) {
                val count = map[char] ?: 0
                if (count >= 1) {
                    map[char] = count - 1
                } else {
                    return result
                }
            }

            result = result + 1
        }

        return result
    }
}