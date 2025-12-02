import java.util.*;
import java.util.Scanner;
public class ParenMatch
{
    public static void main (String[] args)
    {
        Stack s = new Stack();
        String line;
        Scanner scan = new Scanner(System.in);
        System.out.println ("\nParenthesis Matching");
        System.out.print ("Enter a parenthesized expression: ");
        line = scan.nextLine();
        int  errorIndex = -  1;
        for (int i  = 0; i < line.length();  i++)
        {
            char ch  =  line.charAt(i);
            if (ch ==  '(')
            {
                s.push(ch);
            } else if (ch  == ')')
            {
                if (s.isEmpty())
                {
                    errorIndex = i;
                    break;
                }
                else
                {
                    s.pop();
                }
            }
        }
        if (errorIndex !=   -1)
        {
            System.out.println ("\nToo many RIGHT parentheses.") ;
            System.out.println ("Stopped at: " + line.substring(0, errorIndex + 1));
        }
        else if  (!s.isEmpty() )
        {
            System.out.println("\nToo many LEFT parentheses.") ;
        }
        else
        {
            System.out.println ("\nParentheses match!");
        }
    }
}