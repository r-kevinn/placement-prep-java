import java.util.*;
class Solution {
    public int[] productExceptSelf(int[] nums) {
        int prefix=1;
        int suffix=1;
        int n=nums.length;
        int [] ans = new int[nums.length];
        for(int i=0;i<nums.length;i++){
            ans[i]=prefix;
            prefix=prefix *nums[i];
        }
        for(int i=n-1;i>=0;i--){
            ans[i]*=suffix;
            suffix*=nums[i];
        }
        return ans;
}    }
