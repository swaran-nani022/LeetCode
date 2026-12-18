class Solution {
    public int minCost(int n) {
        // int cost=0;
        // while(n!=1){
        //     cost+=n;
        //     int a=n/2;
        //     int b=n/2;
        //     n=a;
        // }
        return n*(n-1)/2;
    }
}