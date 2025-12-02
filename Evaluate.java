import java.util.*;
public class Evaluate
{
    public static void main(String[] args)
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a fully parenthesized expression:");
        String line =  scan.nextLine();
        String[]  tokens = line.split("\\s+");
        Stack<String> ops =    new Stack<>();
        Stack<Double> vals= new Stack<>();
        for  (String token : tokens)
        {
            if(token.equals("("))
            {
            }
            else if(token.equals("+") || token.equals("-") ||
                    token.equals("*") || token.equals("/") ||
                      token.equals("sqrt"))
            {
                 ops.push(token);
            }
            else if(token.equals(")"))
            {
                String op  = ops.pop();
                double v =vals.pop();
                if   (op.equals("sqrt"))
                {
                    v= Math.sqrt(v);
                } else
                {
                    double v2  = v;
                    double v1 =vals.pop();
                    if  (op.equals("+")) v = v1 + v2;
                    if(op.equals("-")) v = v1 - v2;
                    if(op.equals("*")) v = v1 * v2;
                    if   (op.equals("/")) v = v1 / v2;
                }
                  vals.push(v);
            }
            else
            {
                 vals.push(Double.parseDouble(token));
            }
        }
        System.out.println (vals.pop());
    }
}