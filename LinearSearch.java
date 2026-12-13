/* 
public class LinearSearch {

static int LinearSearch(int[] Array,int target){

int n = Array.length-1;
for (int i = 0; i < n; i++) {
if (Array[i] == target) {
    return target;
}        
}
return -1;
}
public static void main(String[] args) {

    int [] Array = {10,20,30,40,50,60,70,80,90,100};
    int target = 50;

    int result = LinearSearch(Array, target);

    if (result != -1) {
        System.out.println("Array Found at :- "+result);
    }else{
        System.out.println("Array not found! ");
    }
}
}
*/

