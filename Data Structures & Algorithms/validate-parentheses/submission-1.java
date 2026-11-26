class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        char[] str = s.toCharArray();
        int n = str.length;
        Set<Character> set = new HashSet<>();
        set.add('{');
        set.add('(');
        set.add('[');

        for (char val : str) {
            if (set.contains(val)) {
                stack.push(val);
            } else if (!stack.isEmpty() && ((val == ')' && stack.peek() == '(') || (val == '}' && stack.peek() == '{') || (val == ']' && stack.peek() == '['))) {
                stack.pop();
            } else return false;
        }


        return stack.isEmpty();
    }
}
