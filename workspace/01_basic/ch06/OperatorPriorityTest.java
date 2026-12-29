package ch06;

public class OperatorPriorityTest {
    public static void main(String[] args) {
        int result = 5 + 3 * 2; // 곱 -> 더하기 = 11
        System.out.println(result);

        //괄호를 사용하면 우선순위를 1순위로 높일 수 있음
        int result2 = (5+ 3) *2; // 16
        System.out.println(result2);

        //2. 비교 연산자와 논리 연산자 우선 순위: 비교 연산자가 우선함
        boolean result3 = ( 10 > 5 ) && ( 3 < 1 ); // 비교 연산자 하고 그 후에 논리 실행

        System.out.println("result3 = " + result3);
    }
}
