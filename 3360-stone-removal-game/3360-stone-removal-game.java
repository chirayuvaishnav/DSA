class Solution {
    public boolean canAliceWin(int n) {
        boolean move = false;
        for(int i=10 ; i>=0 ; i--){
            if(n>=i){
                move=!move;
                n=n-i;
            }
            else
                break;
        }
        return move;
    }
}