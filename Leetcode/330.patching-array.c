int minPatches(int* nums, int numsSize, int n) {
    int patchcount = 0;
    int i = 0;
    long till = 1;
    while(till<=n){
        if(i<numsSize && nums[i]<=till){
            till+=nums[i++];
        }
        else{
            till+=till;
            ++patchcount;
        }
    }
    return patchcount;
}