class Solution {
    fun twoSum(nums: IntArray, target: Int): IntArray {
        val prevMap = mutableMapOf<Int, Int>() 

        for (i in nums.indices) {
            val diff = target - nums[i]
            if (diff in prevMap) {
                return intArrayOf(prevMap.getValue(diff), i)
            }
            prevMap[nums[i]] = i
        }

        return intArrayOf()
    }
}
