class Solution {
    public boolean isPalindrome(String s) {
        int l=0,r=s.length()-1;
       while(l<r){
        while(l<r && !checkAlphNum(s.charAt(l))){
            l++;
        }
        while(l<r && !checkAlphNum(s.charAt(r))){
            r--;
        }
        if(Character.toLowerCase(s.charAt(l))!=Character.toLowerCase(s.charAt(r))){
            return false;
        }
        l++;
        r--;
       }
       return true;
    }

    public boolean checkAlphNum(char c){
        return (c>='a' && c<='z')||(c>='A' && c<='Z')||(c>='0' && c<='9');
    }
}
