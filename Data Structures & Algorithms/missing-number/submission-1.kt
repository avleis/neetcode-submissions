class Solution {
    fun missingNumber(nums: IntArray): Int {
        val seen = HashSet<Int>()

        for (i in 0..nums.size) {
            seen.add(i)
        }

        for (num in seen) {
            if (num !in nums) {
                return num
            }
        }

        return -1
    }
}
