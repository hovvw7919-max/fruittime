package com.competition.login_backend.mapper; // 注意核对你的包名

import com.competition.login_backend.entity.Feedback;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface FeedbackMapper {

    // 写入新留言到数据库
    @Insert("INSERT INTO feedback(content, contact) VALUES(#{content}, #{contact})")
    void insertFeedback(Feedback feedback);

    // 查询所有留言（按时间倒序，最新的在最上面）
    @Select("SELECT * FROM feedback ORDER BY create_time DESC")
    List<Feedback> getAllFeedbacks();
}