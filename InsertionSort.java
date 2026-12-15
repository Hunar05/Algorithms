/* 
public class InsertionSort {
    
    static void InsertionSort(int [] Array){
        
        int n = Array.length;
        for (int i = 0; i < n; i++) {
            
            int key = Array[i];
            int j = i-1;

            while (j>=0 && Array[j]>key) {
                Array[j+1] = Array[j];
                j--;
            }
            Array[j+1] = key;
        }
    }
    public static void main(String[] args) {
        int [] Array = {100,10,90,20,80,30,70,40,60,50};

        System.out.println("Before Sorting an Array :- ");
        for (int elem : Array) {
            System.out.print(elem+" ");
        }

        InsertionSort(Array);

        System.out.println();

        System.out.println("After Sorting an Array :- ");

        for (int elem : Array) {
            System.out.print(elem+" ");
        }
    }
}
*/
