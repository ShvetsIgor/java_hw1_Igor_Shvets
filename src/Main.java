
public class Main {
    public static void main(String[] args) {

        //write type and
//        byte a = 10;
//        byte currA = a;

        int a = -10;
        int currA = a;


        if (a > 0) {
            while (a > 0) {
                currA = a;
                a++;
            }
            System.out.println("MAX = " + (currA) + " MIN = " + (a));
        }

        if (a < 0) {
            while (a < 0) {
                currA = a;
                a--;
            }
            System.out.println("MAX = " + (a) + " MIN = " + (currA));
        }



    }

}