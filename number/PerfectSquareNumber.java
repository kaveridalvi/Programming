public class PerfectSquareNumber {

    //Chcek whether the given number is perfect or not
    

    public static void getNumber(int num) {

        int count = 0;

        for (int i = 1; i <= num; i++) {

            if (i * i == num) {
                System.out.println("Perfect Square Number");
                count++;
                break;
            }
        }

        if (count == 0) {
            System.out.println("Not a Perfect Square Number");
        }
    }

    public static void main(String[] args) {
        getNumber(16);
    }
}