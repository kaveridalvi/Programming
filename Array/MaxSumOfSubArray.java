public class MaxSumOfSubArray 
{
    public static void getArray(int[] a)
    {
        
        int max=Integer.MIN_VALUE;
        for(int i=0;i<a.length;i++)
        {
            for(int j=i;j<a.length;j++)
            {
                int sum=0;
                for(int k=i;k<=j;k++)
                {
                    sum=sum+a[k];
                }
                if(sum>max)
                    {
                        max=sum;
                    }
            }   
        }
        System.out.println(max);
    }
    public static void main(String[] args) {
        int[] a={2,4,6,8,10};
        getArray(a);
    }
    
}
