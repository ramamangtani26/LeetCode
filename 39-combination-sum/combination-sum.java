class Solution {
    public List<List<Integer>> findcombinations(int i,int target,int[] arr,List<List<Integer>> ans,List<Integer> list){
        if(i==arr.length){
            if(target==0){
                ans.add(new ArrayList<>(list));
            }
            return ans;
        }
        if(arr[i]<=target){
            list.add(arr[i]);
            findcombinations(i,target-arr[i],arr,ans,list);
            list.remove((Integer)arr[i]);
        }
        findcombinations(i+1,target,arr,ans,list);
        return ans;
    }
    public List<List<Integer>> combinationSum(int[] arr, int target) {
      List<List<Integer>> ans=new ArrayList<>();
      ans=findcombinations(0,target,arr,ans,new ArrayList<>());
      return ans;

    }
}