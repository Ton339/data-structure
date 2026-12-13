import java.util.Scanner;

public class Main {

    public static void run_queue_array() {
        Scanner input = new Scanner(System.in);
        int size_arr = input.nextInt();
        QueueArray obj_arr = new QueueArray(size_arr);

        String[] checker = new String[3];
        do {
            checker = input.nextLine().split(" ");
            if (checker.length > 0 && !checker[0].isEmpty()) {
                switch (Integer.parseInt(checker[0])) {
                    case 1: // enqueue
                        try {
                            obj_arr.enqueue(Integer.parseInt(checker[1]));
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                        }
                        break;
                    case 2: // dequeue
                        try {
                            System.out.println(obj_arr.dequeue());
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                        }
                        break;
                    case 3: // peek
                        try {
                            System.out.println(obj_arr.peek());
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                        }
                        break;
                    case 4: // size
                        System.out.println(obj_arr.size());
                        break;
                    case 5: // show
                        obj_arr.show();
                        break;
                    case 6: // isEmpty
                        if (obj_arr.isEmpty()) {
                            System.out.println("is empty");
                        } else {
                            System.out.println("not empty");
                        }
                        break;
                    case 7: // isEmpty
                        if (obj_arr.isFull()) {
                            System.out.println("is full");
                        } else {
                            System.out.println("not full");
                        }
                        break;
                }
            }
        } while (!checker[0].equals("-99"));
        input.close();
    }

    public static void run_queue_linked() {
        QueueLink obj_link = new QueueLink();

        Scanner input = new Scanner(System.in);
        String[] checker = new String[3];
        do {
            checker = input.nextLine().split(" ");
            if (checker.length > 0 && !checker[0].isEmpty()) {
                switch (Integer.parseInt(checker[0])) {
                    case 1: // enqueue
                        try {
                            obj_link.enqueue(checker[1]);
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                        }
                        break;
                    case 2: // dequeue
                        try {
                            System.out.println(obj_link.dequeue());
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                        }
                        break;
                    case 3: // peek
                        try {
                            System.out.println(obj_link.peek());
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                        }
                        break;
                    case 4: // size
                        System.out.println(obj_link.size());
                        break;
                    case 5: // show
                        obj_link.show();
                        break;
                    case 6: // isEmpty
                        if (obj_link.isEmpty()) {
                            System.out.println("is empty");
                        } else {
                            System.out.println("not empty");
                        }
                        break;
                }
            }
        } while (!checker[0].equals("-99"));
        input.close();

    }

    public static void run_queue_circle_array() {
        Scanner input = new Scanner(System.in);
        int size_arr = input.nextInt();
        QueueArray obj_arr = new QueueArray(size_arr);

        String[] checker = new String[3];
        do {
            checker = input.nextLine().split(" ");
            if (checker.length > 0 && !checker[0].isEmpty()) {
                switch (Integer.parseInt(checker[0])) {
                    case 1: // enqueue
                        try {
                            obj_arr.enqueue(Integer.parseInt(checker[1]));
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                        }
                        break;
                    case 2: // dequeue
                        try {
                            System.out.println(obj_arr.dequeue());
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                        }
                        break;
                    case 3: // peek
                        try {
                            System.out.println(obj_arr.peek());
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                        }
                        break;
                    case 4: // size
                        System.out.println(obj_arr.size());
                        break;
                    case 5: // show
                        obj_arr.show();
                        break;
                    case 6: // isEmpty
                        if (obj_arr.isEmpty()) {
                            System.out.println("is empty");
                        } else {
                            System.out.println("not empty");
                        }
                        break;
                    case 7: // isEmpty
                        if (obj_arr.isFull()) {
                            System.out.println("is full");
                        } else {
                            System.out.println("not full");
                        }
                        break;
                }
            }
        } while (!checker[0].equals("-99"));
        input.close();
    }

    public static void main(String[] args) {
        //run_queue_array();
        //run_queue_linked();
        run_queue_circle_array();
    }
}
