public class Questão9 {

    public static void main(String[] args) {
        int x = -41;
        int y = 55;

        int temp = x;
        x = y;
        y = temp;

        System.out.println("x = " + x);
        System.out.println("y = " + y);
    }
}