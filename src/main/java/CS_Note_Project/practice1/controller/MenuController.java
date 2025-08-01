package CS_Note_Project.practice1.controller;

import CS_Note_Project.practice1.entity.Menu;
import CS_Note_Project.practice1.service.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
public class MenuController {

    private MenuService menuService;

    @Autowired
    MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    @GetMapping("/menu/view")
    public ResponseEntity<List<Menu>> getList() {
        List<Menu> menus = menuService.findMenuList();
        if (menus != null && !menus.isEmpty()) return ResponseEntity.ok(menus);
        else return ResponseEntity.noContent().build();
    }

    @GetMapping("/menu/{idx}")
    public ResponseEntity<Menu> selectMenu(@PathVariable("idx") int idx) {
        Menu menu = menuService.findAllByIdx(idx);
        if (menu != null) return ResponseEntity.ok(menu);
        else return ResponseEntity.notFound().build();
    }

    @PostMapping("/menu/create")
    public ResponseEntity<String> createMenu(@RequestBody Menu menu) {
        if (menu.getIndate() == null || menu.getIndate().isEmpty())
            menu.setIndate(LocalDate.now().toString());

        menuService.insertMenu(menu);

        return ResponseEntity.ok("게시글 작성 성공");
    }

    @PutMapping("/menu/update/{idx}")
    public void updateMenu(@RequestBody Menu menu, @PathVariable("idx") int idx) {
        menu.setIdx(idx);
        menuService.updateDefinitionAndContent(menu);
    }

    @DeleteMapping("/menu/delete/{idx}")
    public void deleteMenu(@PathVariable("idx") int idx) {
        menuService.deleteAllByIdx(idx);
    }

}
