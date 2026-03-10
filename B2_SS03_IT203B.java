import java.util.ArrayList;
import java.util.List;

public class B2_SS03_IT203B {
    public static void main(String[] args) {
        List<User> users = List.of( new User("alice@gmail.com","",""), new User("bob@yahoo.com","",""), new User("charlie@gmail.com","","") );
        users.stream().filter(user -> user.username().endsWith("@gmail.com")).forEach(System.out::println);
    }
}
