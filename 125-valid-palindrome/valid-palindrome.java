class Solution {
    public boolean isPalindrome(String s) {
       s = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        return recurr(s, 0, s.length()-1);
    }
    public static boolean recurr(String s, int l, int r){
        if(s == null) return false;


        while(l < r){
            if(s.charAt(l) != s.charAt(r)){
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
}