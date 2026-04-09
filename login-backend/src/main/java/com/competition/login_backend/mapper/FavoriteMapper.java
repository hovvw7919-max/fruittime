package com.competition.login_backend.mapper;

import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface FavoriteMapper {
    @Select("SELECT fruit_id FROM favorite WHERE username = #{username}")
    List<Integer> getUserFavorites(@Param("username") String username);

    @Select("SELECT COUNT(1) > 0 FROM favorite WHERE username = #{username} AND fruit_id = #{fruitId}")
    boolean existsFavorite(@Param("username") String username, @Param("fruitId") Integer fruitId);

    @Select("SELECT COUNT(1) > 0 FROM fruit WHERE id = #{fruitId}")
    boolean existsFruit(@Param("fruitId") Integer fruitId);

    @Insert("INSERT INTO favorite(username, fruit_id) VALUES(#{username}, #{fruitId})")
    int addFavorite(@Param("username") String username, @Param("fruitId") Integer fruitId);

    @Delete("DELETE FROM favorite WHERE username = #{username} AND fruit_id = #{fruitId}")
    int removeFavorite(@Param("username") String username, @Param("fruitId") Integer fruitId);
}