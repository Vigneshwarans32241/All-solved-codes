int lengthOfLIS(int* nums, int numsSize) {
    if(numsSize==0){
        return 0;
    }
    int lis[numsSize];
    for(int i = 0;i<numsSize;lis[i++]=1);
    for(int i = 1;i<numsSize;i++){
        for(int j = 0;j<i;j++){
            if(nums[j]<nums[i]) lis[i] = MAX(lis[i],lis[j]+1);
        }
    }
    int maxval = lis[0];
    for(int i = 1;i<numsSize;i++){
        maxval = MAX(maxval,lis[i]);
    }
    return maxval;
}