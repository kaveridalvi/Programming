public class OddIndexElementsSum
{
   //Print the sum of elements which are present at odd index of the array
    public static void getArray(int[] a)
    {
        int sum=0;
        for(int i=0;i<a.length;i++)
        {
            if(i%2==1)
            {
                sum=sum+a[i];
            }
        }
        System.out.println(sum);
    }
    public static void main(String[] args) {
        int[] a={10,20,50,40,11};
        getArray(a);
    } 
}

    

