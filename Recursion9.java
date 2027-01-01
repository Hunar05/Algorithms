//Selection Sort using recursion :- 

/*public class Recursion9 {

    static void SelectionSort(int [] Array,int index){
        if (index>=Array.length) {
            return;
        }

        int minindex = index;

        for (int i = index+1; i < 10; i++) {
            if (Array[i]<Array[minindex]) {
                minindex = i;
            }
        }

        int temp = Array[minindex];
        Array[minindex] = Array[index];
        Array[index] = temp;

        SelectionSort(Array, index+1);
    }
    public static void main(String[] args) {
        int [] Array = {100,10,90,20,80,30,70,40,60,50};

        System.out.println("Before Sorting an Array :- ");
        for (int elem : Array) {
            System.out.print(elem+" ");
        }

        SelectionSort(Array, 0);

        System.out.println();

        System.out.println("After Sorting an Array :- ");

        for (int elem : Array) {
            System.out.print(elem+" ");
        }
    }
}*/
