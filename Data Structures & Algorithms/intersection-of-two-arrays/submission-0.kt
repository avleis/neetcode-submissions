class Solution {
    fun intersection(nums1: IntArray, nums2: IntArray): IntArray {
        val result = mutableListOf<Int>()

        for (numInNums1 in nums1) {
            for (numInNums2 in nums2) {
                if (numInNums1 == numInNums2 && numInNums1 !in result) {
                    result.add(numInNums1)
                }
            }
        }

        return result.toIntArray()
    }
}
