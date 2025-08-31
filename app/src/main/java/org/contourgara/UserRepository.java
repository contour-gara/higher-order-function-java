package org.contourgara;

import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UserRepository {
    public Optional<User> findByName(String name) {
        return Optional.ofNullable(DataBase.users.get(name));
    }

    public void register(User user) {
        System.out.println(user);
    }
}
