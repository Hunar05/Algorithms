/* 
public class MergeSort {

    static void Mergesort(int [] Array,int left,int right){
        if (left<right) {
            
            int mid = left+(right-left)/2;

            Mergesort(Array, left, mid);
            Mergesort(Array, mid+1, right);

            Merge(Array, left,mid,right);
        }
    }
    
    static void Merge(int [] Array,int left,int mid ,int right){

        int n1 = mid-left+1;
        int n2 = right-mid;

        int [] L = new int[n1];
        int [] R = new int[n2];

        for (int i = 0; i < n1; i++) {
            L[i] = Array[left+i];
        }
        for (int j = 0; j < n2; j++) {
            R[j] = Array[mid+j+1];
        }

        int i = 0,j = 0;
        int k = left;

        while (i<n1 && j<n2 ) {
            if (L[i]<=R[j]) {
                Array[k] = L[i];
                i++;
            }else{
                Array[k] = R[j];
                j++;
            }
            k++;
        }

        while (i<n1) {
            Array[k] = L[i];
            i++;
            k++;
        }

        while (j<n2) {
            Array[k] = R[j];
            j++;
            k++;
        }
    }
    public static void main(String[] args) {
        
      int [] Array = {100,10,90,20,80,30,70,40,60,50};

        System.out.println("Before Sorting an Array :- ");
        for (int elem : Array) {
            System.out.print(elem+" ");
        }

        Mergesort(Array, 0, Array.length-1);

        System.out.println();

        System.out.println("After Sorting an Array :- ");

        for (int elem : Array) {
            System.out.print(elem+" ");
        }  
    }
}*/
