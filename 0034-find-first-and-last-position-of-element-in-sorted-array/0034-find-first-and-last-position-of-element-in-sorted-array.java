class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first = findFirst(nums,target);
        int last = findlast(nums,target);

        return new int[]{first ,last};



    }

    public int findFirst(int[] nums , int target){
        
        int n = nums.length;
        int ans = -1;
        int s = 0;
        int e = n-1;

        while(s<=e){
           int mid = s+(e-s)/2;

            if(nums[mid] == target ){
                ans = mid;
                e = mid - 1;
            }else if(nums[mid] < target){
                s = mid + 1;
            }else{
                e = mid - 1;
            }
        }
        return ans;
        
    }
     public int findlast(int[] nums , int target){
        
        int n = nums.length;
        int ans = -1;
        int s = 0;
        int e = n-1;

        while(s<=e){
          int  mid = s+(e-s)/2;

            if(nums[mid] == target ){
                ans = mid;
                s = mid + 1;
            }else if(nums[mid] < target){
                s = mid + 1;
            }else{
                e = mid - 1;
            }
        }
        return ans;
        
    }
}