public class divBy {

  public static void main(String[] args) {
    try {
      // Divide by zero
      int result = 10 / 0;
      System.out.println("Result: " + result);
    } catch (ArithmeticException e) {
      System.out.println("Division by zero error: " + e.getMessage());
    }
  }
}

