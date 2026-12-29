package Exception;

public class Basic_try_catch {
    public void try_catch_eg ()
    {
        int n = 10;
        int m = 0;
        try{
            int ans = n / m;
            System.out.println("Answer: " + ans);
        } catch (ArithmeticException e){
            System.out.println("Error: Division by zero!");
        }
        System.out.println("Program continues...");
    }
    public void try_catch_final_eg () {
        int[] numbers = {1, 2, 3};

        try{
            System.out.println(numbers[5]);
        } catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Exception caught.");
        } finally{
            System.out.println("Finally block executed.");
        }
    }


}
