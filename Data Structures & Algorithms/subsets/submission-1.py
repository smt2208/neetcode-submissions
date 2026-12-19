
class Solution:
    def subsets(self, nums: List[int]) -> List[List[int]]:
        result = []

        def backtrack(index: int, current: List[int]):
            # Base case: decided on every element
            if index == len(nums):
                # Save a copy of current
                result.append(current[:])
                return

            # Choice 1: Pick nums[index]
            current.append(nums[index])
            backtrack(index + 1, current)

            # Backtrack: Undo the pick
            current.pop()

            # Choice 2: Skip nums[index]
            backtrack(index + 1, current)

        backtrack(0, [])
        return result
