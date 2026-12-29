import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
class Solution {
    public boolean isValid(String s) {
        HashMap<Character,Character> store = new HashMap<>();
        ArrayDeque<Character> stack = new ArrayDeque<>();
        store.put(')','(');
        store.put('}','{');
        store.put(']','[');

        for(char c:s.toCharArray()){
            if(store.containsKey(c)){
                if(stack.isEmpty()|| stack.pop()!= store.get(c)){
                    return false;
                }
            }
            else{
                stack.push(c);
            }
        }
        return stack.isEmpty();
        
    }
}
