class Solution {
    public int[] sortArrayByParityII(int[] nums) {
        int[] odd = new int[nums.length/2];
        int[] even = new int[nums.length/2];
        int k=0;
        int j=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]%2==0){
                even[k]=nums[i];
                k++;
            }
            else{
                odd[j]=nums[i];
                j++;
            }
        }
        j--;
        k--;
        Arrays.sort(odd);
        Arrays.sort(even);

        for(int i=nums.length-1;i>=0;i--){
            if(i%2==0){
                nums[i]=even[k];
                k--;
            }
            else{
                nums[i]=odd[j];
                j--;
            }
        }
        return nums;
    }
}