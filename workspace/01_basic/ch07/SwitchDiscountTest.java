package ch07;
/**
 *
 * 회원 등급에 따른 할인 해택 적용 예제
 * A, 골드 등급: 50% 할인
 * B 실버 등급 30%
 * C 브론즈 등급 10%
 * D 일반 등급 0% 할인
 */
public class SwitchDiscountTest {
    public static void main(String[] args) {
        int price = 10000;
        char grade = 'C';
        int discountRate =0; // 할인률
        int lastPrice = price;//할인가
    //if
        if(grade == 'A') {
            discountRate = 50;
        }else if(grade == 'B') {
            discountRate = 30;
        }else if(grade == 'C') {
            discountRate = 10;
        }
    //switch
        switch (grade) {
            case 'A':
                discountRate = 50;
                break;
                case 'B':
                    discountRate = 30;
                    break;
                    case 'C':
                        discountRate = 10;
                        break;
        }
       lastPrice = price - (price * discountRate/ 100);
        System.out.println("등급: " + grade + ", 최종 가격: " + lastPrice + "원");
    }


}
