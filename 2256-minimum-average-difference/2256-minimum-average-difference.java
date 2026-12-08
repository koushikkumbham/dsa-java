class Solution {
    public int minimumAverageDifference(int[] nums) {
    int n=nums.length;
    long[] prefix=new long[nums.length];
    long[] suffix=new long[nums.length];
    long sum=0;
    for(int i=0;i<n;i++){
        sum+=nums[i];
        prefix[i]=sum/(i+1);
    }
    sum=0;
    suffix[n-1]=0;
    for(int i=n-2;i>=0;i--){
        sum+=nums[i+1];
        suffix[i]=sum/(n-i-1);
    }
    long min=Integer.MAX_VALUE;
    int ind=0;
    for(int i=0;i<n;i++){

        if(Math.abs(suffix[i]-prefix[i])<min){
            min=Math.abs(suffix[i]-prefix[i]);
            ind=i;
        }
    }
    return ind;
    }
    }
