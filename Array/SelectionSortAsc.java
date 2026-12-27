public class SelectionSortAsc 
{
    public static void getArray(int[] a)
    {
        for(int turn=0;turn<a.length-1;turn++)
        {
            int min=turn;
            for(int j=turn+1;j<a.length;j++)
            {
                if(a[min]>a[j])
                {
                    min=j;
                }
            }
             int temp=a[turn];
                a[turn]=a[min];
                a[min]=temp;
        }
        for(int i=0;i<a.length;i++)
        {
            System.out.println(a[i]);
        }   
    }
    public static void main(String[] args)
    {
        int[] a={5,7,3,2,4};
        getArray(a);
    }
    
}
