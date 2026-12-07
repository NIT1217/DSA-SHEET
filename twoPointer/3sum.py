class Solution:
    def threeSum(self, nums: list[int]) -> list[list[int]]:
        n=len(nums)
        nums.sort()
        ans=[]

        for i in range (0,n-2):
            if i>0 and nums[i]==nums[i-1]: continue

            k=i+1
            j=n-1

            while k<j:
                sum=nums[i]+nums[j]+nums[k]

                if sum==0 :
                    subans=[]
                    subans.append(nums[i])
                    subans.append(nums[j])
                    subans.append(nums[k])
                    ans.append(subans)
                    k+=1
                    j-=1
                    
                    while k<j and nums[k]==nums[k-1]:k+=1
                    while k<j and nums[j]==nums[j+1]:j-=1

                elif sum>0:j-=1
                else:k+=1

        return ans