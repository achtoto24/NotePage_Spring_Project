package CS_Note_Project.practice1.mapper;

import CS_Note_Project.practice1.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {

    @Insert("INSERT INTO cs_note_db.user(username, password, writer, role) " +
            "VALUES(#{username}, #{password}, #{writer}, #{role})")
    void insertUser(User user);

    @Select("SELECT username, password, writer, role FROM cs_note_db.user WHERE username=#{username}")
    User findAllByUsername(String username);

    @Select("SELECT writer FROM cs_note_db.user WHERE username=#{username}")
    String findWriterByUsername(String username);

}
