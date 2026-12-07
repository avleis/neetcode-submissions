class Solution {
    fun groupAnagrams(strs: Array<String>): List<List<String>> {
        val map = HashMap<String, MutableList<String>>()
    
        for (word in strs) {
            val count = IntArray(26)
            for (char in word) {
                count[char - 'a']++
            }
            val key = count.joinToString("#")
            map.getOrPut(key) { mutableListOf() }.add(word)
        }
        
        return map.values.toList()
    }
}
