public class SumOfOddElements 
{
    public static void getArray(int[] a)
    {
        int sum=0;
        for(int i=0;i<a.length;i++)
        {
            if(a[i]%2==1)
            {
                sum=sum+a[i];
            }
        }
        System.out.println(sum);
    }
    public static void main(String[] args) {
        int[] a={10,25,4,3};
        getArray(a);
    }
}
