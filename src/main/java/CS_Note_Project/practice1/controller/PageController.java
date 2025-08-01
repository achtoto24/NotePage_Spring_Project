package CS_Note_Project.practice1.controller;

import CS_Note_Project.practice1.entity.Menu;
import CS_Note_Project.practice1.service.MenuService;
import CS_Note_Project.practice1.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PageController {

    private UserService userService;
    private MenuService menuService;

    @Autowired
    PageController(UserService userService, MenuService menuService) {
        this.userService = userService;
        this.menuService = menuService;
    }

    @GetMapping("/")
    public String Home() {
        return "index";
    }

    @GetMapping("/loginPage")
    public String loginPage(HttpServletRequest request, Model model) {
        CsrfToken csrfToken = (CsrfToken)request.getAttribute(CsrfToken.class.getName());
        model.addAttribute("_csrf", csrfToken);

        return "login/index";
    }

    @GetMapping("/registerPage")
    public String registerPage(HttpServletRequest request, Model model) {
        CsrfToken csrfToken = (CsrfToken)request.getAttribute(CsrfToken.class.getName());
        model.addAttribute("_csrf", csrfToken);

        return "register/index";
    }

    @GetMapping("/noteAddPage")
    public String noteAddPage(Model model, Authentication authentication) {
        String writer = userService.findWriterByUsername(authentication.getName());
        model.addAttribute("writer", writer);

        return "noteAdd/index";
    }

    @GetMapping("/noteCheckPage")
    public String showNoteCheckPage(@RequestParam("idx") int idx, Model model) {
        Menu menu = menuService.findAllByIdx(idx);
        model.addAttribute("menu", menu);

        return "noteCheck/index";
    }

    @GetMapping("/noteModifyPage")
    public String showNoteModifyPage(@RequestParam("idx") int idx, Model model) {
        Menu menu = menuService.findAllByIdx(idx);
        model.addAttribute("menu", menu);
        return "noteModify/index";
    }


}
