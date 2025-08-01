package CS_Note_Project.practice1.controller;

import CS_Note_Project.practice1.entity.Role;
import CS_Note_Project.practice1.entity.User;
import CS_Note_Project.practice1.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UserController {

    private UserService userService;
    private PasswordEncoder passwordEncoder;

    @Autowired
    UserController(UserService userService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/registerPage")
    public String register(@ModelAttribute User user) {
        String userPassword = user.getPassword();
        String passwordEncoded = passwordEncoder.encode(userPassword);

        user.setPassword(passwordEncoded);
        user.setRole(Role.MEMBER);

        userService.insertUser(user);
        return "redirect:/loginPage";
    }



}
