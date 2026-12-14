class Solution {
    fun nextGreaterElement(nums1: IntArray, nums2: IntArray): IntArray {
        val result = IntArray(nums1.size) { -1 }

        for (i in nums1.indices) {
            val startIndex = nums2.indexOf(nums1[i])
            
            for (j in (startIndex + 1) until nums2.size) {
                if (nums2[j] > nums1[i]) {
                    result[i] = nums2[j]
                    break
                }
            }
        }

        return result
    }
}
