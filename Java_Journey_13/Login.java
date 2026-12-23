class User {
    String username;
    int attempts = 0;

    static int maxAttempts;

    static {
        maxAttempts = 3;
        System.out.println("Security Policy Loaded");
        System.out.println("Maximum Login Attempts: " + maxAttempts);
        System.out.println();
    }

    User(String username) {
        this.username = username;
    }

    static boolean checkEligibility(User u) {
        return u.attempts < maxAttempts;
    }

    void login(boolean correctPassword) {
        if (checkEligibility(this)) {
            if (correctPassword) {
                System.out.println(username + " Login Successful");
                attempts = 0;
            } else {
                attempts++;
                System.out.println(username + " Incorrect Password");
                System.out.println("Attempts: " + attempts);

                if (attempts == maxAttempts) {
                    System.out.println(username + " Account Locked");
                }
            }
        } else {
            System.out.println(username + " Account is Locked");
        }

        System.out.println();
    }
}

public class Login {
    public static void main(String[] args) {

        User u1 = new User("Abinaya");
        User u2 = new User("Arun");
        User u3 = new User("Priya");

        u1.login(true);

        u2.login(false);
        u2.login(false);
        u2.login(false);
        u2.login(true);

        u3.login(false);
        u3.login(true);
    }
}