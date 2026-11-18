package lessons11;

public class SuperSubCatch {
    public static void main(String[] args) {
        try {
            int a = 0;
            int b = 42 / a;
        }catch (ArithmeticException e)  {
            System.out.println("Перехват исключений общего класса Exception.");
        }
        /* Этот оператор catch вообще не будет достигнут,
           так как подкласс ArithmeticException является
            производным от класса Exception. */
        catch (Exception e) {
            // ОШИБКА: недостижимый код!
            System.out.println("Этoт код вообще недостижим.");
        }
    }
}
