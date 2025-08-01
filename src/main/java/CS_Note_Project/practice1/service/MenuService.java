package CS_Note_Project.practice1.service;

import CS_Note_Project.practice1.entity.Menu;
import CS_Note_Project.practice1.mapper.MenuMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuService {

    private MenuMapper menuMapper;

    @Autowired
    MenuService(MenuMapper menuMapper) {
        this.menuMapper = menuMapper;
    }

    public void insertMenu(Menu menu) {
        menuMapper.insertMenu(menu);
    }

    public List<Menu> findMenuList() {
        return menuMapper.findMenuList();
    }

    public Menu findAllByIdx(int idx) {
        return menuMapper.findAllByIdx(idx);
    }

    public void updateDefinitionAndContent(Menu menu) {
        menuMapper.updateDefinitionAndContent(menu);
    }

    public void deleteAllByIdx(int idx) {
        menuMapper.deleteAllByIdx(idx);
    }

}
