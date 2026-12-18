public class RotateArrayL 
{
    public static void getArray(int[] a)
    {
        int first = a[0];

        for(int i=1; i<a.length; i++)
        {
            a[i-1] = a[i];
        }

        a[a.length-1] = first;
    }

    public static void getDisplay(int[] a)
    {
        for(int i=0; i<a.length; i++)
        {
            System.out.println(a[i]);
        }
    }

    public static void main(String[] args) 
    {
        int[] a = {1,2,3,4,5};

        getArray(a);
        getDisplay(a);
    }
}