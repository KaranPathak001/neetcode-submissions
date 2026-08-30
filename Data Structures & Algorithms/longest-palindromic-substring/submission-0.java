class Solution {
    int start = 0;
    int maxlength = 0;
    public String longestPalindrome(String s) {
        if(s.length() < 2){
            return s;
        }
       for(int i = 0 ; i < s.length() ; i++){
          //odd length
          expandAround(s,i,i);
          //even length
          expandAround(s,i,i+1);
        }
        return s.substring(start , start + maxlength);
    }
    private void expandAround(String s , int left , int right){
        while(left>=0 && right < s.length() && s.charAt(left) == s.charAt(right)){
            int length = right - left + 1;

            if(length > maxlength){
                start = left;
                maxlength = length;
            }
            left--;
            right++;
        }
    }
}
