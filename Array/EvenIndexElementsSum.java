public class EvenIndexElementsSum 
{
    //Print the sum of elements which are present at even index of the array
    public static void getArray(int[] a)
    {
        int sum=0;
        for(int i=0;i<a.length;i++)
        {
            if(i%2==0)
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
