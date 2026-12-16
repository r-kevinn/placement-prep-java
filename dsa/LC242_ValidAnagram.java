import java.util.HashMap;
class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        HashMap<Character,Integer> store = new HashMap<>();
        
       
        for(char c : s.toCharArray()){
            store.put(c, store.getOrDefault(c,0)+1);
        }
        for(char c: t.toCharArray()){
            if(!store.containsKey(c)|| store.get(c)==0)
            {
                return false;
            }
            store.put(c,store.get(c)-1);
        }
        return true;
        }
        
    }
    
