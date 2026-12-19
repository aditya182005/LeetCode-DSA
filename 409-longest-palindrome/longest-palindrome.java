class Solution {
    public int longestPalindrome(String s) {
        int[] frequency = new int[128];
        int count = 0;
        for(char c : s.toCharArray())
        {
            frequency[c]++;
        }
        for(int f : frequency)
        {
            count += (f/2)*2;
        }
        if(count < s.length()) count++;
        return count;
    }
}