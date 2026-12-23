public class MinSumOfSubArray 
{
    public static void getArray(int[] a)
    {
        int min=Integer.MAX_VALUE;
        int sum=0;
        for(int i=0;i<a.length;i++)
        {
            for(int j=i;j<a.length;j++)
            {
                for(int k=i;k<=j;k++)
                {
                    sum=sum+a[k];
                }
                if(sum<min)
                {
                    min=sum;
                }
            }
        }
        System.out.println(min);
    }
    public static void main(String[] args) {
        int[] a={2,4,6,7,8};
        getArray(a);
    }
    
}
