class Solution {
    public int characterReplacement(String s, int k) {
    if (s == null || s.isEmpty() || k < 0) {
      return 0;
    }

    int[] freq = new int[26];
    int maxFreq = 0; // highest freq of any single char in window
    int ans = 0;
    int left = 0;

    for (int right = 0; right < s.length(); right++) {
      // include s[right] in window
      char c = s.charAt(right);
      freq[c - 'A']++;
      maxFreq = Math.max(maxFreq, freq[c - 'A']);

      // if we need more than k replacements, shrink from left
      while ((right - left + 1) - maxFreq > k) {
        // remove s[left]
        char leftChar = s.charAt(left);
        freq[leftChar - 'A']--;
        left++;
        // Note: we do NOT decrease maxFreq here;
        // even if maxFreq is now slightly out of date,
        // the window size only grows when justified.
      }

      // window is valid: update answer
      ans = Math.max(ans, right - left + 1);
    }

    return ans;
    }
}
