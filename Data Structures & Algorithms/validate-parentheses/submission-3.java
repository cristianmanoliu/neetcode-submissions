class Solution {

  public boolean isValid(String s) {
    Stack<Character> stack = new Stack<>();

    for (char c : s.toCharArray()) {
      // If opening bracket, push to stack
      if (c == '(' || c == '{' || c == '[') {
        stack.push(c);
      }
      // If closing bracket, check for matching opening bracket
      else if (c == ')' || c == '}' || c == ']') {
        // Stack must be non-empty
        if (stack.isEmpty()) {
          return false;
        }

        char top = stack.pop();

        // Check if brackets match
        if (c == ')' && top != '(') {
          return false;
        }
        if (c == '}' && top != '{') {
          return false;
        }
        if (c == ']' && top != '[') {
          return false;
        }
      }
    }

    // All brackets must be matched (stack empty)
    return stack.isEmpty();
  }
}
