package org.contourgara;

import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class UserRegisterService {
    private final UserRepository userRepository;

    public UserRegisterService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    void execute(String name) {
        if (new CheckUserCreateService(userRepository::findByName).execute(name)) throw new RuntimeException("ユーザー名重複");
        userRepository.register(new User(new Random().nextInt(), name));
    }
}
