
/*public class BinarySearch {

    static int BinarySearch(int [] Array,int target){
        int left = 0;
        int right = Array.length-1;

        while (left<right) {
            int mid = left+(right-left)/2;
            if (Array[mid] == target) {
                return mid;
            }else if (Array[mid]<target) {
                left = mid+1;
            }else{
                right = mid-1;
            }
        }

        return -1;
    }
    public static void main(String[] args) {
        
    int [] Array = {10,20,30,40,50,60,70,80,90,100};
    int target = 50;

    int result = BinarySearch(Array, target);

    if (result != -1) {
        System.out.println("Array Found at :- "+result);
    }else{
        System.out.println("Array not found! ");
    }
    }
}*/
