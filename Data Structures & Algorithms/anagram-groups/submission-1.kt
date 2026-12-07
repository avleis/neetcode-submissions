class Solution {
    fun groupAnagrams(strs: Array<String>): List<List<String>> {
        return strs.groupBy { word -> 
            word.toCharArray().sorted().joinToString("") 
        }.values.toList()
    }
}
