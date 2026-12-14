class Solution {
    fun isIsomorphic(s: String, t: String): Boolean {
        if (s.length != t.length) { 
            return false
        }

        val map = mutableMapOf<Char, Char>()
        val used = mutableListOf<Char>()

        for ((charS, charT) in s.lowercase().zip(t.lowercase())) {
            if (charS in map) {
                if (map[charS] != charT) {
                    return false
                }
            } else {
                if (charT in used) {
                    return false
                }

                map[charS] = charT
                used.add(charT)
            }
        }

        return true
    }
}
