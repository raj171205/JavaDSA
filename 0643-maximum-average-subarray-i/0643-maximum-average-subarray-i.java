class Solution {
    public double findMaxAverage(int[] arr, int k) {
        int n = arr.length;
       int maxi = Integer.MIN_VALUE;
        int sum = 0;
        for(int i=0;i<k;i++){
        sum = sum + arr[i];
        }
        // maxi = Math.max(sum,maxi);
        maxi = sum;

        int j=k;
      
        while(j<n){
            sum = sum + arr[j];
            sum = sum - arr[j-k];
            maxi = Math.max(maxi,sum);
            j++;
        }
        return (double) maxi/k;
    }
}