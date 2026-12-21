import java.util.*;
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap <Integer,Integer> store = new HashMap<>();
        for(int c:nums){
            int currentcount= store.getOrDefault(c,0);
            store.put(c,currentcount+1);  
        }
        PriorityQueue<Integer> minHeap=new PriorityQueue<>((a,b)-> store.get(a) -store.get(b));
        for(int key:store.keySet()){
            minHeap.add(key);
            if(minHeap.size()>k){
                minHeap.poll();
            }
        }
        int[] result = new int[k];
        for(int i=0;i<k;i++){
            result[i]=minHeap.poll();
        }
        return result;
    }
}
