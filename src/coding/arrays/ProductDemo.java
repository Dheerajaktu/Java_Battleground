package coding.arrays;

import java.util.Arrays;

public class ProductDemo {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5 };
        int len = arr.length;
        //Output --> [120, 60, 40, 30, 24]

        int prefixProduct [] = new int[len];
        int suffixProduct [] = new int[len];

        //Finding prefix product Here
        int p1 = 1;
        for(int i = 0; i<len; i++){
            prefixProduct[i] = p1;
            p1 *= arr[i]; 
        }

        //Finding suffix product Here
        int s1 = 1;
        for(int j = len - 1; j>=0; j--){
            suffixProduct[j] = s1;
            s1 *= arr[j]; 
        }
        System.out.println("Prefix:: "+ Arrays.toString(prefixProduct));
        System.out.println("Suffix:: "+ Arrays.toString(suffixProduct));
        // final result
        int[] result = new int[len];

        for(int k = 0; k<len; k++){
            result[k] = prefixProduct[k] * suffixProduct[k];
        }
        System.out.println("Final Result:: "+ Arrays.toString(result));
    }

}
