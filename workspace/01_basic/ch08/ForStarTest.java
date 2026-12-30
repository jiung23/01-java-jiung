package ch08;

public class ForStarTest {
    public static void main(String[] args) {
      start3();
        System.out.println("----------------------");
      start2();
        System.out.println("----------------------");
        start4();
    }
    static void start2() {
        for (int i= 1; i<=5; i++) {
            for (int k=1; k<=5; k++){
                System.out.print("*");
            }
            System.out.println(" ");
        }
    }



    static  void start3() {
        for (int i = 5; i >= 1; i--) {
            for(int j=1; j<=i; j++) {
                System.out.print("*");
            }
            System.out.println(" ");
        }


    }

    static void start4() {
        for(int i=0; i<5; i++) {
            for(int k=0; k<4-i; k++){
                System.out.print(" ");
            }
            for (int k=0; k<i+1; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
