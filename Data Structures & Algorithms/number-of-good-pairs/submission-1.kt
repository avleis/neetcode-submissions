class Solution {
    fun numIdenticalPairs(nums: IntArray): Int {
        return nums.toList()
            .groupingBy { it }
            .eachCount()
            .values
            .sumOf { count -> count * (count - 1) / 2 }
    }
}