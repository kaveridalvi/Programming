public class Factorial {
    public static void getNumber(int num)
    {
        if(num < 0)
        {
            System.out.println("Factorial not possible");
            return;
        }
        int fact=1;
        for(int i=1;i<=num;i++)
        {
            fact=fact*i;
        }
        System.out.println(fact);
    }
    public static void main(String[] args) {
        getNumber(6);
    }
}
