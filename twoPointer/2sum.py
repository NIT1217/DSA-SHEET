class Solution:
    def twoSum(self, nums: list[int], target: int) -> list[int]:
        n=len(nums)
        map={}
        for i in range(0,n):map[nums[i]]=i

        for i in range(0,n):
            curr=nums[i]
            req=target-curr
            if  req in map and map[req] != i: return [i,map[req]]

        return [-1,-1]
