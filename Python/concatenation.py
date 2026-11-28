from typing import List
class Concatenation:
    def getConcatenation(self, nums: List[int]) -> List[int]:
        return nums + nums

nums = [1,2,3,4]
sol = Concatenation();
print (sol.getConcatenation(nums))

nums = list(map(int, input("Enter comma-seprated numbers:").split(",")))
print(nums)
# print(nums.length())