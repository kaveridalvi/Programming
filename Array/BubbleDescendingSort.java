public class BubbleDescendingSort
{
    //Bubble Sort for sorting array in descending order
    public static void getArray(int[] a)
    {
        for(int turn=0;turn<a.length-1;turn++)
        {
            for(int j=0;j<a.length-1-turn;j++)
            {
                if(a[j]<a[j+1])
                {
                    int temp=a[j];
                    a[j]=a[j+1];
                    a[j+1]=temp;
                }
            }
        }
        for(int i=0;i<a.length;i++)
        {
            System.err.println(a[i]);
        }
    }
    public static void main(String[] args) {
        int[] a={5,3,2,4,1,8,9,45,7};
        getArray(a);
    } 
}
