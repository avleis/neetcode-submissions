class Solution {
    fun intersection(nums1: IntArray, nums2: IntArray): IntArray {
        val seen = HashSet<Int>()
        val result = HashSet<Int>()

        for (num in nums1) {
            seen.add(num)
        }

        for (num in nums2) {
            if (num in seen) {
                result.add(num)
            }
        }
        
        return result.toIntArray()
    }
}
