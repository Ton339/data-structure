import java.util.*;
public class RadixSort { 
    // ฟังก์ชันหาค่ามากสุดเพื่อดูว่าต้องทำกี่หลัก
    static int getMax(int[] arr) {
        int max = arr[0];
        for (int num : arr) {
            if (num > max) max = num;
        }
        return max;
    }
    // ฟังก์ชันจัดเรียงตามหลัก exp (1 = หน่วย, 10 = สิบ, 100 = ร้อย)
    static void countSort(int[] arr, int exp) {
        int n = arr.length;
        int[] output = new int[n]; // เก็บผลลัพธ์ชั่วคราว
        int[] count = new int[10]; // คิว 0–9
        // นับจำนวนของแต่ละหลัก
        for (int i = 0; i < n; i++) {
            int digit = (arr[i] / exp) % 10;
            count[digit]++;
        }
        // ทำ cumulative count
        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }
        // สร้าง output array (เก็บกลับจากหลังไปหน้าเพื่อคงความ stable)
        for (int i = n - 1; i >= 0; i--) {
            int digit = (arr[i] / exp) % 10;
            output[count[digit] - 1] = arr[i];
            count[digit]--;
        }
        // คัดลอก output กลับเข้า arr
        for (int i = 0; i < n; i++) {
            arr[i] = output[i];
        }
    }
    // ฟังก์ชันหลัก Radix Sort
    static void radixSort(int[] arr) {
        int max = getMax(arr); // หาค่ามากสุด
        // ทำ countSort ตามแต่ละหลัก
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countSort(arr, exp);
        }
    }
    // ทดสอบการทำงาน
    public static void main(String[] args) {
        int[] arr = {321, 142, 5, 81, 19, 391, 25};     
        System.out.println("ก่อนเรียง: " + Arrays.toString(arr));
        radixSort(arr);
        System.out.println("หลังเรียง: " + Arrays.toString(arr));
    }
}
