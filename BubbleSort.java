/* 
public class BubbleSort {

    static void BubbleSort(int [] Array){

    int n = Array.length-1;
    for (int i = 0; i < n-1; i++) {
        for (int j = 0; j < n; j++) {
        if (Array[j+1]<Array[j]) {
            int temp = Array[j+1];
            Array[j+1] = Array[j];
            Array[j] = temp;
        }
        }
    }
    }
    public static void main(String[] args) {
 
        int [] Array = {100,10,90,20,80,30,70,40,60,50};

        System.out.println("Before Sorting an Array :- ");
        for (int elem : Array) {
            System.out.print(elem+" ");
        }

        BubbleSort(Array);

        System.out.println();

        System.out.println("After Sorting an Array :- ");

        for (int elem : Array) {
            System.out.print(elem+" ");
        }
    }
}
*/

