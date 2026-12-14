class Solution {
    fun firstUniqChar(s: String): Int {
        val map = mutableMapOf<Char, Int>()
        val result: Int

        for (char in s) {
            map[char] = (map[char] ?: 0) + 1 
        }

        for (index in s.indices) {
            if (map[s[index]] == 1) {
                return index
            }
        }

        return -1
    }
}
