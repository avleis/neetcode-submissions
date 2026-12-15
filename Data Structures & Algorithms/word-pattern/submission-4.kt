class Solution {
    fun wordPattern(pattern: String, s: String): Boolean {
        val words = s.split(" ")
        if (pattern.length != words.size) return false

        val charToWord = mutableMapOf<Char, String>()
        val usedWords = mutableSetOf<String>()

        for ((i, char) in pattern.withIndex()) {
            val word = words[i]
            val mappedWord = charToWord[char]

            if (mappedWord == null) {
                if (!usedWords.add(word)) return false
                charToWord[char] = word
            } else if (mappedWord != word) {
                return false
            }
        }

        return true
    }
}