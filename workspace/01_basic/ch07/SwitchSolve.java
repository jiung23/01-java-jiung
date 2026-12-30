package ch07;

public class SwitchSolve {
    public static void main(String[] args) {
        //ADMIN = 관리자 출력
        //USER = 일반 사용자 출력
        //둘다 아니면 권한 없음 출력
        String role = "ADMIN";

        switch (role) {
            case "ADMIN":
                System.out.println("관리자 입니다.");
                break;
            case "USER":
                System.out.println("일반 사용자 입니다.");
                break;
            default:
                System.out.println("권한 없음");
        }

        switch (role) {
            case "ADMIN" -> System.out.println("관리자 권환");
            case "USER" ->System.out.println("일반 사용자");
            default ->
                System.out.println("권한 없음");
        }

        //SUN , STA 경우 주말 출력
        // 나머지 는 평일
        //나머지는 알 수 없음을 출력
        String day = "SUN"; // SUN, MON, TUE, WED, THU, FRI, SAT

        switch (day) {
            case "SUN":
            case "SAT":
                System.out.println("주말 입니다.");
                break;
            case "MON":
            case "TUE":
            case "WED":
            case "THU":
            case "FRI":
                System.out.println("평일 입니다.");
                break;
            default:
                System.out.println("알 수 없는 요일 입니다.");
        }

        switch (day) {
            case "SUN", "SAT" -> System.out.println("주말");
            case "MON", "TUE", "WED", "THU", "FRI" -> System.out.println("평일");
            default -> System.out.println("알 수 없는 요일 입니다.");
        }

        //1이면 하나
        //2이면 둘
        //나머지는 기타 출력
        int number = 2; //1 or 2

        String result;
        switch (number) {
            case 1:
                result = "하나";
                break;
            case 2:
                result = "둘";
                break;

            default:
                result = "기타";
        }
        System.out.println(result);

       result = switch (number) {

            case 1 -> "하나";
            case 2 -> "둘";
            default -> "기타";
        };
    }
}
