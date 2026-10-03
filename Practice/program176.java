// Input: 7
// output: 1 * 3 * 5 * 7

import java.util.*;

class program176
{
    static void Display(int iNo)
    {
        int iCnt=0;
        for(iCnt=1;iCnt<=iNo;iCnt++)                   
        {
            if(iCnt % 2 !=0)
            {
                System.out.print(iCnt);
            }
            else
            {
                System.out.print("*\t");
            }
        }
        System.out.println();

    }
      public static void main(String A[])
    {
        Scanner sobj=new Scanner(System.in);
        int iValue=0;

        System.out.println("Enter the Number of Elements:");
        iValue=sobj.nextInt();

        Display(iValue);

    }
}