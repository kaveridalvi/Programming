public class LinearSearch 
{
    public static int getArray(int[] a, int key)
    {
        for(int i = 0; i < a.length; i++)
        {
            if(a[i] == key)
            {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) 
    {
        int[] a = {2, 4, 6, 8, 10, 120};
        int key = 10;

        int index = getArray(a, key);

        if(index == -1)
        {
            System.out.println("Element not found");
        }
        else
        {
            System.out.println("Element found at index: " + index);
        }
    }
}