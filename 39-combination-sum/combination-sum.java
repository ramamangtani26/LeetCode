class Solution {
    public void findCombinations(int i,int target,int[] arr,List<List<Integer>> ans,List<Integer> list){
        if(i==arr.length){
            if(target==0){
                ans.add(new ArrayList<>(list));
            }
            return ;
        }
        if(arr[i]<=target){
            list.add(arr[i]);
            findCombinations(i,target-arr[i],arr,ans,list);
            list.remove(list.size()-1);
        }
        findCombinations(i+1,target,arr,ans,list);
    }
    public List<List<Integer>> combinationSum(int[] arr, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        findCombinations(0,target,arr,ans,new ArrayList<>());
        return ans;
    }
}