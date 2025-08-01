package CS_Note_Project.practice1.service;

import CS_Note_Project.practice1.mapper.UserMapper;
import CS_Note_Project.practice1.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private UserMapper userMapper;

    @Autowired
    UserService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    public void insertUser(User user) {
        userMapper.insertUser(user);
    }

    public String findWriterByUsername(String username) {
        return userMapper.findWriterByUsername(username);
    }

}
