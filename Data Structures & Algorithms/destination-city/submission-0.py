class Solution:
    def destCity(self, paths: List[List[str]]) -> str:
        city_map = {}
        for path in paths:
            for index, city in enumerate(path):
                if city not in city_map or index == 0:
                    city_map[city] = index

        return max(city_map, key=city_map.get)