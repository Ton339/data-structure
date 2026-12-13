import java.util.Scanner;

// ผมให้ gbt เขียน comment ให้นะครับ
public class Marc_is_Cakewalk {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in); // สร้าง Scanner เพื่อรับค่าจากผู้ใช้
        // รับค่าขนาดของ array (จำนวนเค้ก)
        int size = kb.nextInt();
        int[] cake = new int[size]; // สร้าง array เพื่อเก็บจำนวนแคลอรี่ของเค้กแต่ละชิ้น

        // รับค่าแคลอรี่ของเค้กแต่ละชิ้นจากผู้ใช้
        for (int i = 0; i < cake.length; i++) {
            cake[i] = kb.nextInt();
        }

        // เรียกใช้เมธอด marcsCakewalk เพื่อคำนวณพลังงานรวม และพิมพ์ผลลัพธ์
        long totalEnergy = marcsCakewalk(cake);
        System.out.println(totalEnergy);
    }
    /**
     * คำนวณพลังงานรวมที่ Marc ใช้ในการกินเค้ก โดยใช้สูตร:
     * <pre>
     * (2^0 × cake[0]) + (2^1 × cake[1]) + (2^2 × cake[2]) + ...
     * </pre>
     * ซึ่ง cake จะต้องถูกเรียงลำดับจากแคลอรี่สูงสุดไปต่ำสุดก่อน
     *
     * @param calories อาร์เรย์ของแคลอรี่ของเค้กแต่ละชิ้น
     * @return พลังงานรวมทั้งหมดที่ใช้ในการกินเค้ก (เป็น long เพื่อรองรับค่าที่มาก)
     */
    public static long marcsCakewalk(int[] calories) {
        sortDescending(calories);// เรียงเค้กจากแคลอรี่สูงสุดไปต่ำสุด

        long result = 0;
        long power = 1; // ค่าเริ่มต้นของ 2^0
        // สูตรคำนวณพลังงานรวม: (2^0 × cake[0]) + (2^1 × cake[1]) + (2^2 × cake[2]) + ...
        for (int i = 0; i < calories.length; i++) {
            result += power * calories[i]; // บวกค่าพลังงานที่ใช้กินเค้กแต่ละชิ้น
            power *= 2; // เพิ่มเลขชี้กำลังของ 2 ไปเรื่อยๆ (2^1, 2^2, 2^3, ...)
        }
        return result;
    }
    /**
     * เรียงลำดับอาร์เรย์จากค่ามากไปค่าน้อยด้วยอัลกอริทึม Bubble Sort
     *
     * @param array อาร์เรย์ของจำนวนเต็มที่ต้องการเรียงลำดับ (จะถูกแก้ไขโดยตรง)
     */
    public static void sortDescending(int[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = 0; j < array.length - 1 - i; j++) {
                // ถ้าเค้กชิ้นปัจจุบันมีแคลอรี่น้อยกว่าชิ้นถัดไป ให้สลับตำแหน่ง
                if (array[j] < array[j + 1]) {
                    int temporary = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temporary;
                }
            }
        }
    }
}
