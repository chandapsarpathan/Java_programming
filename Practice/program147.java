import java.util.*;

class ArrayX
{
     public static void Summation(int Arr[])
    {
        for(int iCnt=0;iCnt<Arr.length;iCnt++)
        {
            Arr[iCnt]++;
        }
    }    

}

class program147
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

        int iRet=Summation(Brr);

        System.out.println("Summation is:"+iRet);

        Brr=null;

        System.gc();


    }

}