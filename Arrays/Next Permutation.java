class Solution {
    void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
 
    void reverse(int[] nums, int start) {
        int i=start, j=nums.length-1;
        while(i < j) {
            swap(nums, i, j);
            i++; j--;
        }
    }
 
    public void nextPermutation(int[] nums) {
        int n = nums.length;

        // Step 1: find the pivot
        int pivot = -1;
        for(int i=n-2; i>=0; i--) {
            if(nums[i] < nums[i+1]) {
                pivot = i;
                break;
            }
        }
 
        if(pivot == -1) {
            reverse(nums, 0);
            return;
        }
 
        // Step 2: next larger element
        int idx = -1;
        for(int i=n-1; i>pivot; i--) {
            if(nums[i] > nums[pivot]) {
                idx = i;
                break;
            }
        }
        swap(nums, pivot, idx);
 
        // Step 3: reverse array from index (pivot+1) to last index
        reverse(nums, pivot+1);
    }
}
