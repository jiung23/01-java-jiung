package ch07;

import java.util.Scanner;

public class IfTest {
    public static void main(String[] args) {
        //입력한 숫자가 3의 배수일 경우 3의 배수 입니다. 를 출력
        //3의 배수가 아니라면 홀수, 짝수 여부를 출력


//       int num= 21;
//       if(num %3 ==0) {
//           System.out.println("3의 배수 입니다.");
//       }else {
//           System.out.println("3의 배수가 아닙니다.");
//       }


        int num1 = 20;
        if(num1 %3 ==0) {
            System.out.println("3의 배수입니다");
        }else if(num1 %2 ==0) {
            System.out.println(num1 + " 은 짝수 입니다.");
        }else {
            System.out.println("홀수 입니다.");
        }


    }
}
