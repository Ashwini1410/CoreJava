package Exception;

import java.io.IOException;

public class throw_throws {
    static void checkAge(int age){
        if (age < 18){
            throw new IllegalArgumentException(
                    "Age must be 18 or above"
            );
        }
    }

    public void throw_eg () {
        try {
            checkAge(15);
        }catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }

    static void readData() throws IOException {
        throw new IOException("Unable to read data");
    }

    public void throws_eg () {
        try {
            readData();
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }
}
