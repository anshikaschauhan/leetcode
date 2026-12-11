class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max = 0;
        int left = 0;
        StringBuilder sb = new StringBuilder();
        for(int right = 0; right < s.length(); right++) {
            while(sb.indexOf(String.valueOf(s.charAt(right))) != -1) {
                sb.deleteCharAt(0);
                left++;
            }
            sb.append(s.charAt(right));
            max = Math.max(max, right - left + 1);
        }
        return max;
    }
}
