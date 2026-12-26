class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap <String ,List<String>> store = new HashMap<>();
        if(strs == null || strs.length == 0){
            return new ArrayList<>();
        }
        for(String str:strs){
            String freq = getFrequencyString(str);
            if(store.containsKey(freq)){
                store.get(freq).add(str);
            }    
            else{
                List<String> arr=new ArrayList<>();
                arr.add(str);
                store.put(freq,arr);
            }
        }
        return new ArrayList<>(store.values());
        
    }
    private String getFrequencyString(String str){
        int[] freq = new int[26];

        for(char c:str.toCharArray()){
            freq[c-'a']++;
        }
        StringBuilder freqstr= new StringBuilder(" ");
        char c = 'a';
        for(int i:freq){
            freqstr.append(c);
            freqstr.append(i);
            c++;
        }
        return freqstr.toString();
    }

    
}
