class Solution {
    fun destCity(paths: List<List<String>>): String {
        val startCities = HashSet<String>()
        for (path in paths) {
            startCities.add(path.first())
        }

        for (path in paths) {
            if (path.last() !in startCities) {
                return path.last()
            }
        }

        return ""
    }
}
