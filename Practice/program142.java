import java.util.*;

class program142
{
    public static void main(String A[])
    {
        Scanner sobj=new Scanner(System.in);
        
        int iCnt=0;

        System.out.println("Enter the Number of Elements :");
        int iLenght=sobj.nextInt();  

        // Brr=(int*)malloc(sizeof(int)*iLenght);
        int Brr[]=new int[iLenght];

        System.out.println("Enter the Elements:");

        for(iCnt=0; iCnt<Brr.length; iCnt++)
        {
            Brr[iCnt]=sobj.nextInt();
        }

        System.out.println("Element of the Array are");

        for(iCnt=0; iCnt<Brr.length; iCnt++)
        {
            System.out.println(Brr[iCnt]);
        }

        Brr=null;

        System.gc();


    }

}