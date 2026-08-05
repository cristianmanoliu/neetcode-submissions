class Solution {
 public int[] dailyTemperatures(int[] temperatures) {
    int[] result = new int[temperatures.length];
    Stack<Temperature> stack = new Stack<>();

    for (int i = 0; i < temperatures.length; i++) {
      while (!stack.isEmpty() && stack.peek().temperature < temperatures[i]) {
        Temperature temp = stack.pop();
        result[temp.index] = i - temp.index;
      }
      stack.push(new Temperature(temperatures[i], i));
    }
    return result;
  }

  static class Temperature {
    int temperature;
    int index;

    Temperature(int temperature, int index) {
      this.temperature = temperature;
      this.index = index;
    }
  }
}
