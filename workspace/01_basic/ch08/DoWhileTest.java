package ch08;

import java.util.Scanner;

public class DoWhileTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int menu;

       do {
            System.out.println("== 메뉴 ==");
            System.out.println("1. 아메리카노");
            System.out.println("2. 카페라떼");
            System.out.println("0. 종료");
            System.out.println("메뉴 선택: ");
            menu = sc.nextInt();

            switch (menu) {
                case 1 -> System.out.println("아메리칸");
                case 2 -> System.out.println("카페라떼");
                case 0 -> System.out.println("종료");
                default -> System.out.println("없는 메뉴");
            }
            System.out.println();
        } while (menu != 0);
    }
}
