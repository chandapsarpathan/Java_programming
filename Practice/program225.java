/*
    iRow = 4
    iCol = 4

    a
    a b
    a b c
    a b c d
*/

import java.util.*;

class Program225
{
    public static void main(String A[])
    {
        Scanner sobj=new Scanner(System.in);

        int iValue1 = 0;
        int iValue2 = 0;

        System.out.println("Enter number of rows:");
        iValue1=sobj.nextInt();

        System.out.println("Enter number of column:");
        iValue2=sobj.nextInt();

        Pattern pobj=new Pattern();

        pobj.Display(iValue1,iValue2);
    }
}
class Pattern
{
    public void Display(int iRow,int iCol)
    {
        int i=0,j=0;
        char ch='a';
        // Filter for Diagonal Pattern

        if(iRow != iCol)
        {
            System.out.println("Invalid Parameters");
            System.out.println("Number of Rows And COlumn Should be Same");
            return;
        }

       for(i=1;i<=iRow;i++)
       {
        for(j=1,ch='a';j<=i;j++,ch++)
        {
            System.out.print(ch+"\t");        
        }
        System.out.println();
       }
    }
}