package ch07;

public class SwitchTest {
    public static void main(String[] args) {
        int month = 9;

        switch(month) {
            case 1:
            case 3:
                case 5:
                    case 7:
                        case 8:
                            case 10:
                                case 12:
                                    System.out.println(month +"월의 마지막 날은 31일 입니다.");
                                    break;
            case 2:
                System.out.println(month + "월 달이면 28일이 마지막일 입니다.");
                break;
            case 4:
                case 6:
                    case 9:
            case 11:
                System.out.println(month + "월 달이면 31일이 마지막일 입니다.");
        }

//        switch (month) {
//            case 1:
//                System.out.println(month + "월 달이면 31일이 마지막일 입니다.");
//                break;
//            case 2:
//                System.out.println(month + "월 달이면 28일이 마지막일 입니다.");
//                break;
//            case 3:
//                System.out.println(month + "월 달이면 31일이 마지막일 입니다.");
//                break;
//                case 4:
//                    System.out.println(month + "월 달이면 30일이 마지막일 입니다.");
//                    break;
//            case 5:
//                System.out.println(month + "월 달이면 31일이 마지막일 입니다.");
//                break;
//            case 6:
//                System.out.println(month + "월 달이면 30일이 마지막일 입니다.");
//                break;
//            case 7:
//                System.out.println(month + "월 달이면 31일이 마지막일 입니다.");
//                break;
//            case 8:
//                System.out.println(month + "월 달이면 31일이 마지막일 입니다.");
//                break;
//            case 9:
//                System.out.println(month + "월 달이면 30일이 마지막일 입니다.");
//                break;
//            case 10:
//                System.out.println(month + "월 달이면 31일이 마지막일 입니다.");
//                break;
//            case 11:
//                System.out.println(month + "월 달이면 30일이 마지막일 입니다.");
//                break;
//            case 12:
//                System.out.println(month + "월 달이면 31일이 마지막일 입니다.");
//                break;
//        }
    }
}
