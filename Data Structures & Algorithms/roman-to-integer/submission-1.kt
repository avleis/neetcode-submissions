class Solution {
    fun romanToInt(s: String): Int {
        val symbolToValue = mapOf(
            'I' to 1,
            'V' to 5,
            'X' to 10,
            'L' to 50,
            'C' to 100,
            'D' to 500,
            'M' to 1000
        )


        var result: Int = 0

        for (i in s.indices) {
            val current = symbolToValue[s[i]] ?: 0
            val next = s.getOrNull(i + 1)?.let { symbolToValue[it] } ?: 0

            if (current < next) {
                result -= current
            } else {
                result += current
            }
        }

        return result
    }
}