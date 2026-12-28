class Solution {
    public int maxScore(int[] cardPoints, int k) {
       int lsum = 0, rsum = 0, maxSum = 0; int minsum =0;
       for(int i=0;i<=k-1;i++){
        lsum = lsum + cardPoints[i];
        maxSum = lsum ;
       } 
       int ridx = cardPoints.length-1;
       for(int i=k-1;i>=0;i--){
        lsum =  lsum - cardPoints[i]; 
        rsum = rsum + cardPoints[ridx];
        ridx  = ridx-1;

        maxSum  = Math.max(maxSum,lsum+rsum);
        
       }

       return maxSum;
    }
}