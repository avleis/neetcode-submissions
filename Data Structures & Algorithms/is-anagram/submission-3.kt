class Solution {
    fun isAnagram(s: String, t: String): Boolean {
        if (s.length != t.length) return false
        val map1 = countChars(s)
        val map2 = countChars(t)
        return map1 == map2
    }

    private fun countChars(word: String) : HashMap<Char, Int> {
        val map = hashMapOf<Char, Int>()
        for (letter in word) {
            map[letter] = map.getOrDefault(letter, 0) + 1
        }
        return map
    }
}
