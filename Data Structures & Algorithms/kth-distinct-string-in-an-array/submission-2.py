class Solution:
    def kthDistinct(self, arr: List[str], k: int) -> str:
        hash_map = {}
        for element in arr:
            if element in hash_map:
                hash_map[element] += 1
            else:
                hash_map[element] = 1
                
        for element in arr:
            if hash_map[element] == 1:
                k -= 1
                if k == 0:
                    return element
                    
        return ""