public class Type_casting {

    public static void main(String[] args) {

        int a = 12;
        double b = a;

        System.out.println(b);

        int c = (int) b;
        System.out.println(c);

        TypeCoversion a1 = new TypeCoversion();

        a1.array_conversion();
    }
}

class TypeCoversion {

    public void array_conversion()
    {

        
        double[] arr = {1.0,2.0,3.0,4.0,5.0};

        int n = arr.length;
        
        int[] arr2 = new int[n];

        for(int i = 0;i<n;i++)
        {
            arr2[i] = (int)arr[i];

        }
        for(int i = 0;i<n;i++)
        {
            System.out.println(arr2[i]);
        }
    }



}