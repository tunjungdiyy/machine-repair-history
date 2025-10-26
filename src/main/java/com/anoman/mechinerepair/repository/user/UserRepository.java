package com.anoman.mechinerepair.repository.user;


import com.anoman.mechinerepair.model.user.UserRead;
import com.anoman.mechinerepair.model.user.UserRegister;
import com.anoman.mechinerepair.model.user.UserUpdate;

import java.util.List;

public interface UserRepository {

    void createUser(UserRegister register);

    void updateUser(UserUpdate update);

    UserRead findByUsername(String username);

    UserRead findById(Integer id);

    List<UserRead> findAll();
}
