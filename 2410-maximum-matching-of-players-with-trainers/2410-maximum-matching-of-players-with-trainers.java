class Solution {
    public int matchPlayersAndTrainers(int[] a1, int[] a2) {
        Arrays.sort(a1);
        Arrays.sort(a2);
        int i=0;
        int j=0;
        int ans=0;
        while(i<a1.length && j<a2.length){
            if(a1[i]<=a2[j]){
                ans++;
                i++;
                j++;
            }
            else
                j++;
        }
        return ans;
    }
}