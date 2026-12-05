package SegmentTrees;

public class NumArray {
        int[] orignalArray;
        int[] subTree;
    public NumArray(int[] nums) {
        this.orignalArray = nums;
        this.subTree=new int[nums.length*4];
        buildMySegmentTree(0,0,nums.length-1);
    }

    void buildMySegmentTree(int currIndex, int start, int end) {
        if (start == end){
            subTree[currIndex] = orignalArray[start];
            return;}
        int mid = (start + end) / 2;
        buildMySegmentTree(currIndex * 2 + 1, start, mid);
        buildMySegmentTree(currIndex * 2 + 2, mid + 1, end);
        subTree[currIndex] = subTree[currIndex * 2 + 1] + subTree[currIndex * 2 + 2];
    }

    public int sumRange(int left, int right) {
        if (left < 0 || right >= orignalArray.length || left > right)
            return -1;

        return calculateFromSegmentTree(
                0, 0, orignalArray.length - 1, left, right);
    }
    public int calculateFromSegmentTree(int currIndex, int start, int end, int left, int right) {
            if (right < start || left > end) {
                return 0;
            }
            
            if (start >= left && end <= right) {
                return subTree[currIndex];
            }
            
            int mid = (start + end) / 2;
            
            return calculateFromSegmentTree(2 * currIndex + 1 , start, mid, left, right) + 
                    calculateFromSegmentTree(2 * currIndex + 2 , mid + 1, end, left, right);
        }

    public void update(int index, int val) {
        orignalArray[index]=val;
        updateTree(0, 0, orignalArray.length - 1, index);
    }

   public void updateTree(int currIndex,int start,int end,int index){
    if(start==end && start==index){
        subTree[currIndex] = orignalArray[index];
        return;
    }
    int mid = (start+end)/2;
    if(index>=start && index<=mid){
        updateTree(currIndex*2+1,start,mid,index);
    }
    else{
        updateTree(currIndex*2+2,mid+1,end,index);
    }
    subTree[currIndex] = subTree[currIndex*2+1]+subTree[currIndex*2+2];
   }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * obj.update(index,val);
 * int param_2 = obj.sumRange(left,right);
 */ {
    
}
