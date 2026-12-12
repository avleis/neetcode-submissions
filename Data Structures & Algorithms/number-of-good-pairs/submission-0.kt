class Solution {
    fun numIdenticalPairs(nums: IntArray): Int {
        var result = 0
        for (i in 0 until nums.size) {
            for (j in i until nums.size) {
                if (nums[i] == nums[j] && i < j) {
                    result++
                }
            }
        }
        return result
    }
}