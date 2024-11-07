// package SortArgs;

import java.util.Arrays;

public class SortArgs {
    public static void sort(String[] args) {
        int[] tabInt = new int[args.length];

        for (int i = 0; i < args.length; i++) {
            tabInt[i] = Integer.parseInt(args[i]);
        }

        Arrays.sort(tabInt);

        String s = "";
        for (int i = 0; i < args.length; i++) {
            s += String.valueOf(tabInt[i]);
            if (i != tabInt.length-1) {
                s += " ";
            }
        }
        System.out.println(s);
    }
}
