import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // Task 1
        System.out.println();
        System.out.println("-- Task 1 --");

        //int
        int[] arrInt = new int[3];

        for (int i = 0; i < arrInt.length; i++) {
            arrInt[i] = i + 1;
        }
        System.out.print("int: ");
        System.out.println(Arrays.toString(arrInt));

        //double
        double[] arrDouble = {1.57, 7.654, 9.986};
        System.out.print("double: ");
        System.out.println(Arrays.toString(arrDouble));

        //my
        char[] arrChar = {'a', 'b', 'c', 'd'};
        System.out.print("my: ");
        System.out.println(Arrays.toString(arrChar));

        // Task 2
        System.out.println();
        System.out.println("-- Task 2 --");

        System.out.println();
        System.out.println("int: ");
        for (int i = 0; i < arrInt.length; i++) {
            if (i < arrInt.length - 1) {
                System.out.print(arrInt[i] + ",");
            } else System.out.println(arrInt[i]);
        }

        System.out.println();
        System.out.println("double: ");
        for (int i = 0; i < arrDouble.length; i++) {

            if (i < arrDouble.length - 1) {
                System.out.print(arrDouble[i] + ",");
            } else System.out.println(arrDouble[i]);
        }

        System.out.println();
        System.out.println("my: ");
        for (int i = 0; i < arrChar.length; i++) {

            if (i < arrChar.length - 1) {
                System.out.print(arrChar[i] + ",");
            } else System.out.println(arrChar[i]);


        }


        // Task 3
        System.out.println();
        System.out.println("-- Task 3 --");

        System.out.println();
        System.out.println("int: ");
        for (int i = arrInt.length - 1; i >= 0; i--) {
            if (i > 0) {
                System.out.print(arrInt[i] + ",");
            } else System.out.println(arrInt[i]);
        }

        System.out.println();
        System.out.println("double: ");
        for (int i = arrDouble.length - 1; i >= 0; i--) {
            if (i > 0) {
                System.out.print(arrDouble[i] + ",");
            } else System.out.println(arrDouble[i]);
        }


        System.out.println();
        System.out.println("my: ");
        for (int i = arrChar.length - 1; i >= 0; i--) {
            if (i > 0) {
                System.out.print(arrChar[i] + ",");
            } else System.out.println(arrChar[i]);
        }

        // Task 4
        System.out.println();
        System.out.println("-- Task 4 --");

        for (int i = 0; i < arrInt.length; i++) {
            if (arrInt[i] % 2 != 0) {
                arrInt[i]++;
            }
        }
        System.out.println(Arrays.toString(arrInt));


    }
}