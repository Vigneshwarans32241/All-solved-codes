class Solution:
    def result(self,nums,l,index):
        if index>=len(nums):
            return
        l.append(nums[nums[index]])
        index+=1
        self.result(nums,l,index)
    def buildArray(self, nums: List[int]) -> List[int]:
        l = []
        self.result(nums,l,0)
        return l
    