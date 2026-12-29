public class EvenElementsOfArray 
{
    //Print the even elements from the array
    public static void getArray(int[] a)
    {
        for(int i=0;i<a.length;i++)
        {
            if(a[i]%2==0)
            {
                System.out.println(a[i]);
            }

        }
    }
    public static void main(String[] args) {
        int[] a={10,25,4,9};
        getArray(a);
    }
    
}
