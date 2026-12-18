class Solution {
    fun missingNumber(nums: IntArray): Int {
        val sum: Int = nums.sum()
        var expected: Int = (0..nums.size).sum()
        return expected - sum
    }
}
