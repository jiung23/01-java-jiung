package ch08;

import java.util.Scanner;

public class ForGuGuDanTest {
    public static void main(String[] args) {

        //구구단 출력
        Scanner sc=new Scanner(System.in);

        System.out.print("숫자를 입력해 주세요: ");
       int num1=  sc.nextInt();


        for(int i= num1; i<=9; i++) {
            System.out.println("-----------------------------");
            for (int j=1; j<=9; j++) {
                System.out.println(i+ " * "+ j + " = " + (i*j));
            }
        }
    }
}
