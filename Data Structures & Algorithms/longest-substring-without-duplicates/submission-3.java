class Solution {
    public int lengthOfLongestSubstring(String s) {
      if (s == null || s.isEmpty()) {
      return 0;
    }
    int maxLength = 0;
    int leftSlider = 0;
    Set<String> seenChars = new HashSet<>();
    for (int rightSlider = 0; rightSlider < s.length(); rightSlider++) {
      String currentChar = String.valueOf(s.charAt(rightSlider));
      // If the character is already seen, move the left slider
      while (seenChars.contains(currentChar)) {
        seenChars.remove(String.valueOf(s.charAt(leftSlider)));
        leftSlider++;
      }
      // Add the current character to the set
      seenChars.add(currentChar);
      // Calculate the maximum length of substring without repeating characters
      maxLength = Math.max(maxLength, rightSlider - leftSlider + 1);
    }
    return maxLength;
    }
}
