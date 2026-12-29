class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) return false;
        int[] match = new int[26];
        for(int i=0;i<s.length();i++){
            match[s.charAt(i) - 'a']++;
            match[t.charAt(i) - 'a']--;
        }
        for(int i=0;i<26;i++){
            if(match[i]!=0) return false;
        }
        return true;
    }
}
