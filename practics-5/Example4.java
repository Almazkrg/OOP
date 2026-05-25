import java.util.*;

public class Example4 {
   public static void main(String[] args) {
      double leftOperand, result, rightOperand;
      String leftString, operator, rightString;
      StringTokenizer tokenizer;
      Scanner in = new Scanner(System.in);

      tokenizer = new StringTokenizer(in.nextLine(), "+-*/", true);

      try {
         leftString = tokenizer.nextToken();
         operator = tokenizer.nextToken();
         rightString = tokenizer.nextToken();

         leftOperand = Double.parseDouble(leftString);
         rightOperand = Double.parseDouble(rightString);

         if (operator.equals("+")) result = leftOperand + rightOperand;
         else if (operator.equals("*")) result = leftOperand * rightOperand;
         else if (operator.equals("-")) result = leftOperand - rightOperand;
         else if (operator.equals("/")) {
            if (rightOperand == 0) {
               System.out.println("Divide by zero");
               return;
            }
            result = leftOperand / rightOperand;
         }
         else result = 0;

         System.out.println("Result: " + result);

      } catch (NoSuchElementException nsee) {
         System.out.println("not All");
      } catch (NumberFormatException nfe) {
         System.out.println("not number");
      }
   }
}