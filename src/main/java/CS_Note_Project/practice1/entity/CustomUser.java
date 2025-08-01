package CS_Note_Project.practice1.entity;


import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.User;

public class CustomUser extends User {

    private CS_Note_Project.practice1.entity.User user;

    public CustomUser(CS_Note_Project.practice1.entity.User user) {
        super(user.getUsername(), user.getPassword(), AuthorityUtils.createAuthorityList(user.getRole().toString()));
    }

}
