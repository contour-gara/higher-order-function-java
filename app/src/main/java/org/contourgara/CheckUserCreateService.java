package org.contourgara;

import java.util.Optional;
import java.util.function.Function;

public class CheckUserCreateService {
    private final Function<String, Optional<User>> findUserByNameFunction;

    public CheckUserCreateService(Function<String, Optional<User>> findUserByNameFunction) {
        this.findUserByNameFunction = findUserByNameFunction;
    }

    public boolean execute(String name) {
        return findUserByNameFunction.apply(name).isPresent();
    }
}
