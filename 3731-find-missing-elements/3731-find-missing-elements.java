class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        int n=nums.length;
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0;i<n;i++){
            list.add(nums[i]);
        }
      for(int i=0;i<n;i++){
         if(nums[i]<min){
            min=nums[i];
         }
         if(nums[i]>max){
            max=nums[i];
         }
      }
      ArrayList<Integer> list2 = new ArrayList<>();
      for(int i=min;i<=max;i++){
          if(list.contains(i)){
            continue;
          }  
          else{
            list2.add(i);
          }
      }
      return list2;
    }
}