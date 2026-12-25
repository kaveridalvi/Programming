public class BubbleAscendingSort 
{
    //Bubble Sort for sorting array in ascending order
    public static void getArray(int[]a)
    {
        for(int turn=0;turn<a.length-1;turn++)
        {
            for(int j=0;j<a.length-1-turn;j++)
            {
                if(a[j]>a[j+1])
                {
                    int temp=a[j];
                    a[j]=a[j+1];
                    a[j+1]=temp;
                }
            }
        }
        for(int i=0;i<a.length;i++)
        {
            System.out.println(a[i]);
        }
    }

    public static void main(String[] args) {
        int[] a={5,4,1,3,2};
        getArray(a);
    }
    
}
