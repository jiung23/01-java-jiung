package ch05;

public class TypeCastingTest {
    public static void main(String[] args) {
        int a = 2100000000;
        double b = (double) a; //작은 타입을 큰 타입으로 바꿀때는 굳이 안적어 줘도 됨


        System.out.println(a+ " -> "+ b);

        double pi = 3.14;
        int p = (int) pi;

        System.out.println(pi+ " -> "+ p);

    }
}
