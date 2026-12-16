public class HarshadNo 
{
    //Check Whether the given number is perfect or not

    public static void getNumber(int num)
    {
        int temp=num;
        int sum=0;
        while(num>0)
        {
            int rem = num%10;
            sum=sum+rem;
            num=num/10;
        }
        if(temp%sum==0)
        {
            System.out.println("The given number is harshad number.");
        }
        else{
            System.out.println("The given number is not harshad number.");
        }
    }
    public static void main(String[] args) {
        getNumber(18);
    }
    
}
