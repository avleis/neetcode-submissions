class Solution {
    fun hasDuplicate(nums: IntArray): Boolean {
        var map = mutableListOf<Int>()
        for (num in nums) {
            if (num in map) return true
            map.add(num)
        }
        return false
    }
}
