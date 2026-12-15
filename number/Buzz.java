public class Buzz {
    public static void getNumber(int num)
    {
        int rem=num%10;
        if(num%7==0 || rem==7)
        {
            System.out.println("Buzz Number");
        }
        else{
            System.out.println("Not Buzz Number");
        }
    }
    public static void main(String[] args) {
        getNumber(14);
    }
}
