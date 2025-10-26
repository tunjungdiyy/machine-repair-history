package com.anoman.mechinerepair.service.user;


import com.anoman.mechinerepair.model.user.UserAuth;
import com.anoman.mechinerepair.model.user.UserRead;
import com.anoman.mechinerepair.repository.user.UserRepository;
import com.anoman.mechinerepair.repository.user.UserRepositoryImpl;
import com.anoman.mechinerepair.security.BCrypt;

public class UserServiceImpl implements UserService{

    UserRepository userRepository = new UserRepositoryImpl();

    @Override
    public Boolean login(UserAuth userAuth) {

        UserRead userRead = userRepository.findByUsername(userAuth.getUsername());

        if (userRead.getId() == null) {
            return false;
        } else {
            if (BCrypt.checkpw(userAuth.getPassword(), userRead.getPassword())) {
                return true;
            } else {
                return false;
            }
        }

    }
}
