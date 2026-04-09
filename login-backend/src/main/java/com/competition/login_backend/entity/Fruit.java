package com.competition.login_backend.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class Fruit {
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @Min(value = 1, message = "水果ID必须大于0")
    private Integer id;

    @NotBlank(message = "水果名称不能为空")
    @Size(max = 100, message = "水果名称不能超过100个字符")
    private String name;

    // 👇 新增：品种字段
    @Size(max = 100, message = "品种不能超过100个字符")
    private String variety;
    // 👇 新增：点赞数字段
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Integer likes;

    // 👇 在最下面补上对应的 Get 和 Set
    public Integer getLikes() { return likes; }
    public void setLikes(Integer likes) { this.likes = likes; }
    private String season;
    private String description;
    private String imageUrl;

    // ... 保持之前的 Get/Set 不变 ...

    // 👇 新增：品种的 Get 和 Set
    public String getVariety() { return variety; }
    public void setVariety(String variety) { this.variety = variety; }

    // (把之前的 id, name, season, description, imageUrl 的 get/set 留在下面)
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name == null ? null : name.trim(); }
    public String getSeason() { return season; }
    public void setSeason(String season) { this.season = season == null ? null : season.trim(); }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description == null ? null : description.trim(); }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

}