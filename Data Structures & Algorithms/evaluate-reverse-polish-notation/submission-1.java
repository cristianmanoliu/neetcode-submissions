class Solution {

  public int evalRPN(String[] tokens) {
    Stack<Integer> stack = new Stack<>();

    for (String token : tokens) {
      // Check if token is an operator
      if (token.equals("+") || token.equals("-") ||
          token.equals("*") || token.equals("/")) {

        // Pop two operands (order matters!)
        int secondOperand = stack.pop();
        int firstOperand = stack.pop();

        // Apply operation and push result
        int result = applyOperation(firstOperand, secondOperand, token);
        stack.push(result);
      } else {
        // Token is a number, push to stack
        stack.push(Integer.parseInt(token));
      }
    }

    // Final result is the only value left on stack
    return stack.pop();
  }

  private int applyOperation(int first, int second, String operator) {
    switch (operator) {
      case "+":
        return first + second;
      case "-":
        return first - second;
      case "*":
        return first * second;
      case "/":
        return first / second;  // Division truncates toward zero in Java
      default:
        throw new IllegalArgumentException("Invalid operator: " + operator);
    }
  }
}
