class Solution {
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        Arrays.sort(arr2);
        int ans = 0;
        for(int i = 0;i<arr1.length;i++){
            int low = 0;
            int high = arr2.length;
            int target = arr1[i]-d;
            while(low<high){
                int mid = low+(high-low)/2;
                if(arr2[mid]>=target) high = mid;
                else low = mid+1;
            }
            if(low<arr2.length && arr2[low]>=target && arr2[low]<=target+2*d) continue;
            else ans++;
        }
        return ans;   
    }
}