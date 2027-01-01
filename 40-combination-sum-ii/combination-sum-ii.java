class Solution {
    public List<List<Integer>> findcomb(int ind,int target,int[] arr,List<List<Integer>> ans,List<Integer> list){
        if(target==0){
            ans.add(new ArrayList<>(list));
        }
        for(int i=ind;i<arr.length;i++){
            if(i>ind && arr[i]==arr[i-1]){
                continue;
            }
            if(arr[i]>target){
                break;
            }
        
                list.add(arr[i]);
                findcomb(i+1,target-arr[i],arr,ans,list);
                list.remove((Integer)arr[i]);
            
        }
        return ans;
    }
    public List<List<Integer>> combinationSum2(int[] arr, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        Arrays.sort(arr);
        ans=findcomb(0,target,arr,ans,new ArrayList<>());
        return ans;
    }
}