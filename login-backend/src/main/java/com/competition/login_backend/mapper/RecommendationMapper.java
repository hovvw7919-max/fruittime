package com.competition.login_backend.mapper;

import com.competition.login_backend.entity.Recommendation;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface RecommendationMapper {

    // 1. 接收吃货的情报，塞进信箱
    @Insert("INSERT INTO recommendation(fruit_name, reason) VALUES(#{fruitName}, #{reason})")
    void insert(Recommendation rec);

    // 2. 店长去后台查看所有情报
    @Select("SELECT * FROM recommendation")
    List<Recommendation> findAll();

    // 3. 店长处理完情报后，把它从信箱里销毁
    @Delete("DELETE FROM recommendation WHERE id = #{id}")
    void deleteById(Integer id);
}