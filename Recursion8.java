//Bubble sort using recursion :- 

/*public class Recursion8 {

    static void BubbleSort(int [] Array,int index){
        if (index<=0) {
            return;
        }

        for (int i = 0; i < index; i++) {
            if (Array[i]>Array[i+1]) {
                int temp = Array[i];
                Array[i] = Array[i+1];
                Array[i+1] = temp;
            }
        }

        BubbleSort(Array, index-1);
    }
    public static void main(String[] args) {
        
        int [] Array = {100,10,90,20,80,30,70,40,60,50};

        System.out.println("Before Sorting an Array :- ");
        for (int elem : Array) {
            System.out.print(elem+" ");
        }

        BubbleSort(Array,Array.length-1);

        System.out.println();

        System.out.println("After Sorting an Array :- ");

        for (int elem : Array) {
            System.out.print(elem+" ");
        }
    }
}*/
