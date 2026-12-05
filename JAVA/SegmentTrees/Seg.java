
class Segment{
    int[] arr;
    Segment(int[] nums){
        arr = new int[nums.length*4];
        build(0,0,nums.length-1,nums);
    }   

    void build(int index,int left , int right,int[] nums){
        if(left == right){
            this.arr[index]=nums[left];
            return ;
        }
        int mid = left+(right-left)/2;
        build(2*index+1, left,mid, nums);
        build(2*index+2,mid + 1,right, nums);

        this.arr[index]=arr[2*index+1]+arr[2*index+2];
    }

    int sumRange(int index,int leftIndex,int rightIndex,int left,int right){
        if(leftIndex > right || rightIndex < left) return 0;
        if(leftIndex >= left && rightIndex <= right){
            return arr[index];
        }
        int mid = (leftIndex+rightIndex)/2;

        return sumRange(2*index+1, leftIndex, mid, left, right)+sumRange(2*index+2, mid+1, rightIndex, left, right);

    }       


}
public class Seg{
    public static void main(String[] args) {
        int[] arr = {1,2,3,7,5,3,9,7};

    }
}