class Solution {
    public int evalRPN(String[] tokens) {
     Stack<String> stack = new Stack<>();
     // evaluating the expression is pretty good concept

     Set<String> set = new HashSet<>();
     set.add("+");
     set.add("-");
     set.add("*");
     set.add("/");
     int result = 0;
     for (String token : tokens) {
        if (set.contains(token)) {
            // need to caculate
            int secondNum = Integer.parseInt(stack.pop());
            int firstNum = Integer.parseInt(stack.pop());

            switch (token) {
                case "+" : {
                    result = firstNum + secondNum;
                    break;
                }
                case "-" : {
                    result = firstNum - secondNum;
                    break;
                }
                 case "*" : {
                    result = (firstNum * secondNum);
                    break;
                }
                case "/" : {
                    result = (firstNum / secondNum);
                    break;
                }
            }
            stack.push(String.valueOf(result));

        } else {
            stack.push(token);
        }
     }
     return Integer.parseInt(stack.peek());
    }
}
