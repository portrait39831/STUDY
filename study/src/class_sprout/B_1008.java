package study.src.class_sprout;
import java.util.*;

public class B_1008 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double a = sc.nextInt();
        double b = sc.nextInt();
        System.out.println(a/b); 
        //int와 int의 계산은 int형으로 반환하므로 다른 자료형을 사용해야 함.
        //근데 float 쓰면 유효 자릿수가 6~7자리라서 오차 범위가 10^-9보다 벌어짐. 그래서 double 써야 함....

        sc.close();
    }
}
