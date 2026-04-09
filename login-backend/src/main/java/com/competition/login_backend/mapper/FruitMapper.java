package com.competition.login_backend.mapper;
import org.apache.ibatis.annotations.*;
import com.competition.login_backend.entity.Fruit;

import java.util.List;

@Mapper
public interface FruitMapper {

    @Select("SELECT * FROM fruit")
    List<Fruit> findAll();

    // 👇 注意看 INSERT 语句里，我们加上了 variety 和 #{variety}
    @Insert("INSERT INTO fruit(name, variety, season, description, image_url) VALUES(#{name}, #{variety}, #{season}, #{description}, #{imageUrl})")
    void insertFruit(Fruit fruit);

    // 👇 新增：根据水果的专属 ID，把它从数据库里彻底抹除！
    @org.apache.ibatis.annotations.Delete("DELETE FROM fruit WHERE id = #{id}")
    void deleteFruit(Integer id);

    // 👇 新增：分页查询！offset 是跳过几个，limit 是拿几个
    @Select("SELECT * FROM fruit LIMIT #{offset}, #{limit}")
    List<Fruit> findByPage(@Param("offset") int offset, @Param("limit") int limit);

    // 👇 新增：每次调用这个方法，就让对应 id 的水果 likes 自动 +1！
    @org.apache.ibatis.annotations.Update("UPDATE fruit SET likes = likes + 1 WHERE id = #{id}")
    void incrementLikes(Integer id);
    // 👇 新增：根据 ID 更新水果的各项文字信息
    @Update("UPDATE fruit SET name=#{name}, variety=#{variety}, season=#{season}, description=#{description} WHERE id=#{id}")
    void updateFruitText(Fruit fruit);
}
