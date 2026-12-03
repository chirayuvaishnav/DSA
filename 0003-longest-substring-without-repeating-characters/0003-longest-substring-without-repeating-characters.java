class Solution {
    public int lengthOfLongestSubstring(String s) {
        int len=0;
        int l=0;
        int r=0;
        int res=0;
        ArrayList<Character> check = new ArrayList<>();
        while(r<s.length()){
            if(!check.contains(s.charAt(r))){
                check.add(s.charAt(r));
            }
            else if(check.contains(s.charAt(r))){
                while(l<=r){
                    if(s.charAt(l)==s.charAt(r)){
                        check.remove(Character.valueOf(s.charAt(l)));
                        l++;
                        check.add(s.charAt(r));
                        break;
                    }
                    else{
                        check.remove(Character.valueOf(s.charAt(l)));
                        l++;
                    }
                }
            }
            len=r-l+1;
            res=Math.max(res,len);
            r++;
        }
        return res;
    }
}