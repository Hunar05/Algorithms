//Binary Search :- 

/*public class Recursion7 {

    static int BinarySearch(int [] Array,int left,int right,int target){
        if (left>right) {
            return -1;
        }

        int mid = left+(right-left)/2;

        if (Array[mid] == target) {
            return mid;
        }else if(Array[mid]<target){
            return left = mid+1;
        }else{
            return right = mid-1;
        }
    }
    public static void main(String[] args) {
        
        int [] Array = {10,20,30,40,50,60,70,80,90,100};
    int target = 50;

    int result = BinarySearch(Array, 0, Array.length-1, target);

    if (result != -1) {
        System.out.println("Array Found at :- "+result);
    }else{
        System.out.println("Array not found! ");
    }
    }
}*/
