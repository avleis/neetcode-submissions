class Solution {
    fun isIsomorphic(s: String, t: String): Boolean {
        if (s.length != t.length) { 
            return false
        }

        val map: HashMap<Char, Char> = hashMapOf()
        val used = hashSetOf<Char>()

        for ((charS, charT) in s.zip(t)) {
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
