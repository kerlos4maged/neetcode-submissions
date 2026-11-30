class Solution {
     
public  boolean isValid(String s) {
        Hashtable<Character, Character> values = new Hashtable();
        values.put(')', '(');
        values.put(']', '[');
        values.put('}', '{');

        Deque<Character> stack = new ArrayDeque<Character>();

        for (char charValue : s.toCharArray()) {
            if (values.contains(charValue)) {
                stack.push(charValue);
            } else {
                if (stack.isEmpty() || stack.pop() != values.get(charValue)) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }


}
