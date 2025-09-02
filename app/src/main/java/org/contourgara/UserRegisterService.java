package org.contourgara;

import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class UserRegisterService {
    private final UserRepository userRepository;
    private final CheckUserCreateService checkUserCreateService;

    public UserRegisterService(UserRepository userRepository) {
        this.userRepository = userRepository;
        this.checkUserCreateService = new CheckUserCreateService(userRepository::findByName);
    }

    void execute(String name) {
        if (checkUserCreateService.execute(name)) throw new RuntimeException("ユーザー名重複");
        userRepository.register(new User(new Random().nextInt(), name));
    }
}
