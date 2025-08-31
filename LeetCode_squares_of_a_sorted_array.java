class Solution {
  //New Approach#1
  //T(C(N) and S(C(N)==O(N) as it requires contigous space alllocation iteratively 
    public int[] sortedSquares(int[] nums) {//sortedSquares funct declare
        int i=0,j=nums.length-1;//var's Declare
        int ptr=j;//pointer Var's Declare
        int[] out=new int[nums.length];//output arr's length declare
        while(i<=j){//Nums's Left_To_Right_Indx Iteration
            if(Math.abs(nums[i])>Math.abs(nums[j])){//Checking Nums's Left to Right Indxing 
                out[ptr]=nums[i]*nums[i];//Output's Right Indx's Sqauring 
                i++;//Post-Incr. Right Indx
            }
            else{
                out[ptr]=nums[j]*nums[j];//Output's Left Indx's Sqauring 
                j--;//Dec Left indx
        }
        ptr--;//Dec Ptrs
        }return out;//Printing Output 
            }
}
//Old Approach 

    //     int tmp=0;
    //    int out=0;
    //    for(int i=0;i<nums.length;i++){
    //       for(int j=i+1;j<nums[0].length;++j){
    //         out=Math.pow(nums[i],2.0);
    //             if(nums[j]>nums[i]){
    //                 tmp=nums[i];
    //                 nums[i]=nums[j];
    //                 nums[j]=tmp;
    //                 out=tmp;
    //             }
    //             else out=0;
    //    } 
    //    }return out; 
