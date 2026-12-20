class Solution {
    fun hasDuplicate(nums: IntArray): Boolean {
        val used = hashSetOf<Int>()
        for (num in nums) {
            if (num in used) {
                return true
            }
            used.add(num)
        }
        return false
    }
}
