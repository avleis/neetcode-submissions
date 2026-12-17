class Solution {
    fun containsNearbyDuplicate(nums: IntArray, k: Int): Boolean {
        val seen = HashSet<Int>()
        for (i in nums.indices) {
            if (!seen.add(nums[i])) {
                return true
            }

            if (seen.size > k) {
                seen.remove(nums[i - k])
            }
        }
        return false
    }
}
