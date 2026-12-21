
class KthLargest {
    private int k;
    private PriorityQueue<Integer> minHeap;

    public KthLargest(int k, int[] nums) {
        this.k = k;
        // Java's PriorityQueue is already a Min-Heap by default
        this.minHeap = new PriorityQueue<>();

        // Feed initial numbers through add() so the heap stays capped at size k
        for (int num : nums) {
            add(num);
        }
    }

    public int add(int val) {
        minHeap.offer(val);

        // Drop the smallest element whenever the heap holds more than k values
        if (minHeap.size() > k) {
            minHeap.poll();
        }

        // The smallest of the top k elements is the kth largest overall
        return minHeap.peek();
    }
}
