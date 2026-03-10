import java.util.Optional;

public class B3_SS03_IT203B {
    public static void main(String[] args) {

        UserRepository repo = new UserRepository();

        Optional<User> result = repo.findUserByUsername("alice");

        if (result.isPresent()) {
            System.out.println("Welcome " + result.get().username());
        } else {
            System.out.println("Guest login");
        }
    }
}
