package study.src.class_sprout;
import java.util.*;

public class B_11382 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long a = sc.nextLong();
        long b = sc.nextLong();
        long c = sc.nextLong();

        System.out.println(a + b + c); //long 범위는 9 * 10^18이라서 3*10^12는 무난하게 커버됨

        sc.close();
    }
}
