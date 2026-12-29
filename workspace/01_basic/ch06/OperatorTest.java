package ch06;

public class OperatorTest {
    public static void main(String[] args) {
            int num1 = 5;
            int num2 = 28;
            int num3;
            int num4;
            double num5;

            num3 = num2 * num1; //140
            num4 = num2 % num1; //5 나머지 3
            num5 = (double) num2 / num1;

        System.out.println(num2 + " * " + num1 +" = " + num3 );
        System.out.println(num2 + " % " + num1 +" = " + num4 );
        System.out.println(num2 + " / " + num1 +" = " + num5 );

        System.out.println("++" + num1 + " =" + ++num1);
        System.out.println( num1 +"++ " + " = " + num1++);
        System.out.println(num1);


    }
}
