//Insertion sort :- 

/*public class Recursion10 {

 static void InsertionSort(int [] Array,int index){
    if (index>=Array.length) {
        return;
    }

    int key = Array[index];
    int i = index-1;

    if (i>=0 && Array[i]>key) {
        Array[i+1] = Array[i];
        i--;
    }
    Array[i+1] = key;

    InsertionSort(Array, index+1);
 }
    public static void main(String[] args) {
        
        int [] Array = {100,10,90,20,80,30,70,40,60,50};

        System.out.println("Before Sorting an Array :- ");
        for (int elem : Array) {
            System.out.print(elem+" ");
        }

        InsertionSort(Array,0);

        System.out.println();

        System.out.println("After Sorting an Array :- ");

        for (int elem : Array) {
            System.out.print(elem+" ");
        }
    }
}*/
