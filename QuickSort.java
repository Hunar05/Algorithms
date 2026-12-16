/* 
public class QuickSort {

    static void QuickSort(int [] Array,int left,int right){
        if (left<right) {
            
            int pi = Partition(Array,left,right);

            QuickSort(Array, left, pi-1);
            QuickSort(Array, pi+1, right);
        }
    }
    
    static int Partition(int [] Array,int left,int right){

        int piviot = Array[right];
        int i = left-1;

        for (int j = left; j < right; j++) {
            if (Array[j]<=piviot) {
                i++;
                int temp = Array[i];
                Array[i] = Array[j];
                Array[j] = temp;
            }
        }

        int temp = Array[i+1];
        Array[i+1] = Array[right];
        Array[right] = temp;

        return i+1;
    }
    public static void main(String[] args) {
        int [] Array = {100,10,90,20,80,30,70,40,60,50};

        System.out.println("Before Sorting an Array :- ");
        for (int elem : Array) {
            System.out.print(elem+" ");
        }

        QuickSort(Array, 0,Array.length-1);

        System.out.println();

        System.out.println("After Sorting an Array :- ");

        for (int elem : Array) {
            System.out.print(elem+" ");
        }
    }
}
*/
