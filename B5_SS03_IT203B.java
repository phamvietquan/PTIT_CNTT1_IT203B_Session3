import java.util.List;

public class B5_SS03_IT203B {
    public static void main(String[] args) {

        List<User> users = List.of(
                new User("alexander", "a@gmail.com", "ACTIVE"),
                new User("charlotte", "c@gmail.com", "ACTIVE"),
                new User("Benjamin", "b@gmail.com", "ACTIVE"),
                new User("tom", "t@gmail.com", "INACTIVE"),
                new User("anna", "a@yahoo.com", "ACTIVE")
        );

        users.stream()
                .sorted((u1, u2) -> u2.username().length() - u1.username().length())
                .limit(3)
                .map(User::username)
                .forEach(System.out::println);
    }
}
