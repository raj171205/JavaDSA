class Solution {
    public static boolean check(String str){
        int x = 0;
        int y = str.length()-1;
        while(x<y){
            if(str.charAt(x) != str.charAt(y)){
                return false;
            }
                x++;
                y--;
            
        }
        return true;
    }
    public String longestPalindrome(String s) {
        String ans = "";
        for(int i=0;i<s.length();i++){
            for(int j=i+1;j<=s.length();j++){
                String res = s.substring(i,j);
                if(check(res) && res.length()>ans.length()){
                    ans = res;
                }
            }
        }
        return ans;
    }
}