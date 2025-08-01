package CS_Note_Project.practice1.mapper;

import CS_Note_Project.practice1.entity.Menu;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface MenuMapper {

    @Insert("INSERT INTO cs_note_db.menu(keyword, def, content, indate) " +
            "VALUES(#{keyword}, #{def}, #{content}, #{indate})")
    public void insertMenu(Menu menu);

    @Select("SELECT idx, keyword, def, content, indate FROM cs_note_db.menu ORDER BY idx DESC")
    public List<Menu> findMenuList();

    @Select("SELECT idx, keyword, def, content, indate FROM cs_note_db.menu WHERE idx=#{idx}")
    public Menu findAllByIdx(int idx);

    @Update("UPDATE cs_note_db.menu SET def=#{def}, content=#{def} WHERE idx=#{idx}")
    public void updateDefinitionAndContent(Menu menu);

    @Delete("DELETE FROM cs_note_db.menu WHERE idx=#{idx}")
    public void deleteAllByIdx(int idx);


}
