/* 
public class ReversingArray {
public static void main(String[] args) {
 
    int [] Array = {50,40,30,20,10};
    int n = Array.length;
    int l = Math.floorDiv(n, 2);

    System.out.println("Array Before Reversing :- ");

    for (int elem : Array) {
        System.out.print(elem+" ");
    }

    for (int i = 0; i < l; i++) {
        int temp = Array[n-i-1];
        Array[n-i-1] = Array[i];
        Array[i] = temp;
    }

    System.out.println();

    System.out.println("After Reversing An Array :- ");

    for (int elem : Array) {
        System.out.print(elem+" ");
    }

}
}*/
