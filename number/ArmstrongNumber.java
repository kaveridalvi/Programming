public class ArmstrongNumber 
{

    public static int getCount(int num)
    {
        int count=0;
        while(num>0)
        {
            count++;
            num=num/10;
        }
        return count;
    }

    public static int getSum(int num,int count)
    {
        int sum=0;
        while(num>0)
        {
            int rem=num%10;
            int product=1;
            for(int i=1;i<=count;i++)
            {
                product=product*rem;
            }
            num=num/10;
            sum=sum+product;
        }
        return sum;
    }
    public static void main(String[] args) {
        
        int num=153;
        getCount(num);
        getSum(num, getCount(num));
        if(num==getSum(num,getCount(num)))
        {
            System.out.println("Armstrong Number");
        }
        else{
            System.out.println("Not Armstrong Number");
        }
    }
}
