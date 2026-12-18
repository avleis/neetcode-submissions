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
        var i: Int = 0

        while (i < s.length) {
            val current = s[i]
            val next = s.getOrNull(i + 1)

            if (current == 'I' && (next == 'V' || next == 'X')) {
                result += symbolToValue[next] ?: 0
                result -= 1
                i += 2
            } else if (current == 'X' && (next == 'L' || next == 'C')) {
                result += symbolToValue[next] ?: 0
                result -= 10
                i += 2
            } else if (current == 'C' && (next == 'D' || next == 'M')) {
                result += symbolToValue[next] ?: 0
                result -= 100
                i += 2
            } else {
                result += symbolToValue[s[i]] ?: 0
                i++
            }
        }

        return result
    }
}