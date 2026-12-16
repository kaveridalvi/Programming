public class Fibonacci
{
    public static void getNumber(int num)
    {
        int num1=0;
        int num2=1;
        for(int i=1;i<=num;i++)
        {
            System.out.println(num1);
            int next=num1+num2;
            num1=num2;
            num2=next;
        }
    }
    public static void main(String[] args) {
        getNumber(10);
    }
    
}
