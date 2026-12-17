import java.util.*;
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap <String ,List<String>> store = new HashMap<>();
        char[] arr;
        for(String word: strs){
            arr=word.toCharArray();
            Arrays.sort(arr);
            String sortedword=new String(arr);
            if(!store.containsKey(sortedword)){
                store.put(sortedword, new ArrayList<>());
            }
            store.get(sortedword).add(word);
        }
        return new ArrayList<>(store.values());
    }
}
