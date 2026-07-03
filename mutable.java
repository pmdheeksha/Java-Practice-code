import java.util.Arrays;

public class mutable {

    public static void twice(int[] arr1) {

        for(int i = 0; i < arr1.length; i++) {
            arr1[i] = arr1[i] * 2;
        }

    }

    public static void main(String[] args) {

        int[] arr1 = {10,32,45,65,102,24};

        System.out.println("Before Modifying: " + Arrays.toString(arr1));

        twice(arr1);

        System.out.println("After Modifying: " + Arrays.toString(arr1));

    }
}