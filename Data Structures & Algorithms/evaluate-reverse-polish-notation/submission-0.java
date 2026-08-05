class Solution {
  public int evalRPN(String[] tokens) {
    int[] stack = new int[tokens.length];
    int index = 0;
    for (String token : tokens) {
      switch (token) {
        case "+":
          stack[index - 2] += stack[index - 1];
          index--;
          break;
        case "-":
          stack[index - 2] -= stack[index - 1];
          index--;
          break;
        case "*":
          stack[index - 2] *= stack[index - 1];
          index--;
          break;
        case "/":
          stack[index - 2] /= stack[index - 1];
          index--;
          break;
        default:
          stack[index++] = Integer.parseInt(token);
      }
    }
    return stack[0];
  }
}
