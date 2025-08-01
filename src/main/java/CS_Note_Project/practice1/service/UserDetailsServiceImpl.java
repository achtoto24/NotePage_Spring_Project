package CS_Note_Project.practice1.service;

import CS_Note_Project.practice1.entity.CustomUser;
import CS_Note_Project.practice1.entity.User;
import CS_Note_Project.practice1.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private UserMapper userMapper;

    @Autowired
    UserDetailsServiceImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User user = userMapper.findAllByUsername(username);

        if (user == null) {
            throw new UsernameNotFoundException(username + "이 존재하지 않습니다.");
        }

        return new CustomUser(user);

    }

}
