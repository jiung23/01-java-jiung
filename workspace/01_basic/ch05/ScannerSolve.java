package ch05;

import java.util.Scanner;

public class ScannerSolve {
    public static void main(String[] args) {
        System.out.println("=== [문제 1] Scanner로 두 수의 합계와 평균 출력 ===");
        Scanner scanner = new Scanner(System.in);

        // [문제 1] 사용자에게 이름(문자열), 국어 점수(정수), 영어 점수(정수)를 입력받아
        // 이름, 총점, 평균(소수 첫째 자리)을 출력하세요.
        // 힌트: nextLine(), nextInt(), System.out.printf()를 활용하세요.
        // 예상 출력 (입력 예: 하루, 90, 85):
        // 하루님의 총점: 175, 평균: 87.5

        // 이곳에 코드를 작성하세요.
        double aver=0.0;
        int sum = 0;
        Scanner scanner1 = new Scanner(System.in);

        System.out.print("이름 입력: ");
        String name = scanner1.nextLine();

        System.out.print("국어 점수 입력: ");
        int score1 = scanner1.nextInt();

        System.out.print("영어 점수 입력: ");
        int score2 = scanner1.nextInt();

        sum = score1 + score2;
        aver = (score1+ score2) /2;

        System.out.printf("다음 결과 - 이름: %s, 총 점수: %d, 평균 %.1f",  name, sum, aver);

        scanner.close();
    }
}
