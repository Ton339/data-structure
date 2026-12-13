import java.util.Scanner;

public class Main02 {
    public static int valueIn(char op) {
        switch (op) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 3;
            case '^':
                return 6;
            case '(':
                return 7;
            case ')':
                return 0;
            default:
                return -1; // ถ้าไม่ใช่ operator
        }
    }

    public static int valueOut(char op) {
        switch (op) {
            case '+':
            case '-':
                return 2;
            case '*':
            case '/':
                return 4;
            case '^':
                return 5;
            case '(':
                return 0;
            // ) ไม่เข้าสต็กเลย
            default:
                return -1;
        }
    }

    public static void run_postfix() {
        StackLink obj_link = new StackLink();

        Scanner input = new Scanner(System.in);
        String checker = "";

        while (true) {
            checker = input.next();
            if (checker.equals("exit")) {
                break;
            }
            for (int i = 0; i < checker.length(); i++) {
                //System.out.println(checker.charAt(i));
                char c = checker.charAt(i);
                if (!(c >= '0' && c <= '9')) {
                    if (obj_link.isEmpty()) {
                        obj_link.push(c);
                    } else {
                        if (valueIn(obj_link.peek().toString().charAt(0)) < valueOut(c)) {
                            obj_link.push(c);
                        } else if (valueIn(obj_link.peek().toString().charAt(0)) == valueOut(c)) {
                            System.out.print(obj_link.pop());
                        } else {
                            while (!obj_link.isEmpty()
                                    && valueIn(obj_link.peek().toString().charAt(0)) >= valueOut(c)) {
                                System.out.print(obj_link.pop());
                            }
                            obj_link.push(c);

                        }
                    }

                }
                else {
                    System.out.print(c);
                }
            }
            if (obj_link.isEmpty()) {
                while (!obj_link.isEmpty()) {
                    System.out.print(obj_link.pop());
                }
            }
        }
        input.close();
    }

    public static void main(String[] args) {
        run_postfix();
    }
}
