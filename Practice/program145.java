import java.util.*;

class program145
{
    public static void Updater(int Arr[])
    {
        int iCnt=0;
        for(iCnt=0;iCnt<Arr.length;iCnt++)
        {
            Arr[iCnt]++;
        }
    }
    public static void main(String A[])
    {
        System.out.println("Array before function call:");

        int Brr[]={10,20,30,40,50};

        int iCnt=0;

        for(iCnt=0;iCnt<Brr.length;iCnt++)
        {
            System.out.println(Brr[iCnt]);
        }

        int iRet=Updater(Brr);

        System.out.println("Array after function call:");

         for(iCnt=0;iCnt<Brr.length;iCnt++)
        {
            System.out.println(Brr[iCnt]);
        }




    }
}