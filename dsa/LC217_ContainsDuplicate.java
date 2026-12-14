import java.util.HashMap;
class Solution {
    public boolean containsDuplicate(int[] nums) {
    HashMap <Integer,Integer> store = new HashMap<>();
    int i;
    for(i=0;i<nums.length;i++){
       if( store.containsKey(nums[i])){
       return true;
       }
       store.put(nums[i],1);
    }  
   return false;
    }
}import java.util.HashMap;
class Solution {
    public boolean containsDuplicate(int[] nums) {
    HashMap <Integer,Integer> store = new HashMap<>();
    int i;
    for(i=0;i<nums.length;i++){
       if( store.containsKey(nums[i])){
       return true;
       }
       store.put(nums[i],1);
    }  
   return false;
    }
}
