class Solution {
        public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();

        for (String token : tokens) {
            switch (token) {
                case "+" -> {
                    int firstItem = stack.pop();
                    int secondItem = stack.pop();
                    stack.push(firstItem + secondItem);
                }
                case "-" -> {
                    int firstItem = stack.pop();
                    int secondItem = stack.pop();
                    stack.push(secondItem - firstItem);
                }
                case "*" -> {
                    int firstItem = stack.pop();
                    int secondItem = stack.pop();
                    stack.push(firstItem * secondItem);
                }
                case "/" -> {
                    int firstItem = stack.pop();
                    int secondItem = stack.pop();
                    int divValue = (secondItem / firstItem);
                    stack.push(divValue);
                }
                default -> {
                    int currentValue = Integer.parseInt(token);
                    stack.push(currentValue);
                }
            }
        }

        return stack.peek();
    }

}
