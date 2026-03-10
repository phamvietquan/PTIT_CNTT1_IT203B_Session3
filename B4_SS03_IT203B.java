import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class B4_SS03_IT203B {
    public static void main(String[] args) {

        List<User> users = List.of(
                new User("alice", "alice@gmail.com", "ACTIVE"),
                new User("bob", "bob@yahoo.com", "ACTIVE"),
                new User("alice", "alice2@gmail.com", "ACTIVE"),
                new User("charlie", "charlie@gmail.com", "INACTIVE")
        );
        Map<String, User> uniqueUsers = users.stream()
                .collect(Collectors.toMap(
                        User::username,
                        u -> u,
                        (existing, replacement) -> existing
                ));

        uniqueUsers.values().forEach(System.out::println);
    }
}

