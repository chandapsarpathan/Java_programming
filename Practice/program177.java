// Input: 7
// output: 1 * 2 * 3 * 4

import java.util.*;

class program177
{
    static void Display(int iNo)
    {
        int iCnt=0;
        int iCount=1;      //icount=0;
         
        for(iCnt=1;iCnt<=iNo;iCnt++)        //iCount=1 in loop               
        { 
            if(iCnt % 2 == 0)
            {
                System.out.print("*\t");
            }
            else
            {
                System.out.print(iCount+"\t");
                iCount++;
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