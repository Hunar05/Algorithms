/* 
public class SelectionSort {

    static void SelectionSort(int [] Array){

        int n = Array.length;

        for (int i = 0; i < n; i++) {
            
            int minindex = i;

            for (int j = i+1; j < n; j++) {
                if (Array[minindex]>Array[j]) {
                    minindex = j;
                }
            }

            int temp = Array[i];
            Array[i] = Array[minindex];
            Array[minindex] = temp;
        }
    }
    public static void main(String[] args) {
    
     int [] Array = {100,10,90,20,80,30,70,40,60,50};

        System.out.println("Before Sorting an Array :- ");
        for (int elem : Array) {
            System.out.print(elem+" ");
        }

        SelectionSort(Array);

        System.out.println();

        System.out.println("After Sorting an Array :- ");

        for (int elem : Array) {
            System.out.print(elem+" ");
        }   
    }
}
*/
