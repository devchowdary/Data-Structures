class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        long current = 0, answer = 0;
        for(int i = 0; i < s.length(); i++){
            int count = s.charAt(i) - 'a';
            current += i + 1 - last[count];
            answer += current;
            last[count] = i + 1;
        }
        return answer;
    }
}