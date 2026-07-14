package ru.netology.User_Service.repository;

import org.springframework.stereotype.Repository;
import ru.netology.User;

import java.util.Map;
import java.util.Optional;

@Repository
public class UserReposirory {

    private final Map<Integer, User> users =
            Map.of(1, new User(1, "1", "1", "2", "1"),
                    2, new User(2, "2", "1", "2", "1"));

    public Optional<User> getById(int userId) {
        return Optional.ofNullable(users.get(userId));
    }
}
