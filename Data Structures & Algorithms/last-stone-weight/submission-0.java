class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        //now putting at the stones in the heap 
        for(int stone:stones){
            maxHeap.add(stone);
        }

        //keep smashing while at least 2 stones remains
        while(maxHeap.size()>1){
            int heaviest=maxHeap.poll();
            int secondHeaviest=maxHeap.poll();
            if(heaviest!=secondHeaviest){
                maxHeap.add(heaviest-secondHeaviest);
            }
        }

        if(maxHeap.isEmpty()) return 0;
        else return maxHeap.poll();
    }
}
