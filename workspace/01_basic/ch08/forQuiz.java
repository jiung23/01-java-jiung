package ch08;

public class forQuiz {
    public static void main(String[] args) {
        //1~ 100합계
        int sum=0;

        for(int i =1; i<=100; i++) {
            sum+=i;
        }
        System.out.println("1~100의 합은: " + sum);
        //1~100홀수 합계

        int sum2=0;

        for(int i =1; i<=100; i++) {
            if(i % 2 != 0) {
                sum2+=i;
            }
        }
        System.out.println("1~100의 홀수의 합은: " + sum2);

        //1~100 짝수 합계

        //1~100홀수 합계

        int sum3=0;

        for(int i =1; i<=100; i++) {
            if(i%2==0) {
                sum3+=i;
            }
        }
        System.out.println("1~100의 홀수의 합은: " + sum3);
    }
}
