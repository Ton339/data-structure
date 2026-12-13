public class ProjectEuler129 {

    public static void main(String[] args) {
        
        // เป้าหมายคือ A(n) > 1,000,000
        int limit = 1000000;
        
        // เราจะเริ่มค้นหา n ตั้งแต่ 1,000,001 เป็นต้นไป
        // (เพราะโจทย์บอกว่า A(n) มักจะใกล้เคียงกับ n)
        int n = limit;

        while (true) {
            n++; // เลื่อนไปตรวจสอบ n ตัวถัดไป

            // 1. คัดกรอง n: ต้องไม่หารด้วย 2 หรือ 5 ลงตัว (gcd(n, 10) == 1)
            if (n % 2 == 0 || n % 5 == 0) {
                continue; // ข้าม n ตัวนี้ไป
            }

            // 2. หาค่า A(n) (คือ k)
            int k = 1;
            
            // ใช้ long สำหรับ remainder เพื่อป้องกัน overflow
            // ตอนที่ (remainder * 10 + 1) อาจมีค่าเกิน Integer.MAX_VALUE
            // ก่อนที่จะนำไป % n
            long remainder = 1; // เริ่มที่ R(1) % n

            while (remainder != 0) {
                // คำนวณ R(k+1) % n จาก R(k) % n
                // R(k+1) = R(k) * 10 + 1
                remainder = (remainder * 10 + 1) % n;
                k++;
            }

            // 3. ตรวจสอบ: ตอนนี้ k คือ A(n) ที่น้อยที่สุด
            if (k > limit) {
                // ถ้า k (คือ A(n)) มากกว่า 1,000,000
                // เราก็เจอ n ตัวแรกที่ต้องการ
                System.out.println("The least value of n for which A(n) first exceeds " + limit + " is: " + n);
                break; // หยุดการค้นหา
            }
        }
    }
}



