package Exception;

public class custom_exception {
    static void validate(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above.");
        }

        System.out.println("Registration successful");
    }

    public void un_checked_custom_exception_eg(){
        try {
            withdraw(5000, 7000);
        } catch (InsufficientBalanceException e){
            System.out.println(e.getMessage());
        }
    }

    static void withdraw(int balance, int amount){
        if (amount > balance){
            throw new InsufficientBalanceException("Insufficient balance.");
        }

        System.out.println("Withdrawal successful");
    }
}
