package ch08;

public class ForBreakContinueTest {
    public static void main(String[] args) {

//        for (int i = 0; i <5 ; i++) {
//            if(i == 3) {
//                break;
//            }
//            System.out.println("break 출력: " + i);
//        }


        int sum=0;
        for (int i = 1; i<=100 ; i++) {
            if(i %2 ==0) {
                continue;
            }
            sum+= i;
        }
        System.out.println("1~100 홀수의 합계: " +sum);
    }
}
