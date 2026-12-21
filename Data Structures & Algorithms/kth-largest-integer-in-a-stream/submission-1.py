import heapq
from typing import List

class KthLargest:
    def __init__(self, k: int, nums: List[int]):
        self.k = k
        # Python's heapq is already a Min-Heap (no need to negate values here)
        self.min_heap = []

        for num in nums:
            self.add(num)

    def add(self, val: int) -> int:
        heapq.heappush(self.min_heap, val)

        # Remove the smallest value if size exceeds k
        if len(self.min_heap) > self.k:
            heapq.heappop(self.min_heap)

        # Index 0 holds the smallest element of the Min-Heap (the kth largest)
        return self.min_heap[0]
