import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static boolean isInteger(String s) {
        try {
            Integer.parseInt(s);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static int valueIn(String op) {
        switch (op) {
            case "+":
            case "-":
                return 1;
            case "*":
            case "/":
                return 3;
            case "^":
                return 6;
            case "(":
            case "[":
            case "{":
                return 7;
            case ")":
            case "]":
            case "}":
                return 0;
            default:
                return -1; // ไม่ใช่ operator
        }
    }

    public static int valueOut(String op) {
        switch (op) {
            case "+":
            case "-":
                return 2;
            case "*":
            case "/":
                return 4;
            case "^":
                return 5;
            case "(":
            case "[":
            case "{":
                return 0;
            // ) ไม่เข้า stack
            default:
                return -1;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // รับค่า
        String textString;
        while (true) {
            textString = input.next();
            if (textString.equals("exit")) {
                break;
            }
        }

        String[] inputArray = textString.split("(?<=.)");
        ArrayList<String> outputArray = new ArrayList<>();

        StackLink Stack = new StackLink();

        for (int i = 0; i < inputArray.length; i++) {
            if (isInteger(inputArray[i])) {
                System.out.print(inputArray[i]);
            } else {
                Stack.push(inputArray[i]);
            }
        }

        for (String s : outputArray) {
            System.out.print(s);
        }
    }
}
