package org.example;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Scanner;

public class CharAtClass {

    public static StringBuffer enterTextFromKeyboard() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Text: ");
        String input = sc.nextLine();
        StringBuffer sb = new StringBuffer(input);
        return sb;
    }

    public static void ChartAtMethod() {
        StringBuffer strb = CharAtClass.enterTextFromKeyboard();
        String str = strb.toString();
        if (str != null && str.length() > 4) {
            System.out.println("CharAt: " + str.charAt(4));
        } else {
            System.out.println("Input is too short for charAt(4).");
        }
    }
}
