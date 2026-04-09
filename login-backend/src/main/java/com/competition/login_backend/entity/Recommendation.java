package com.competition.login_backend.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class Recommendation {
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Integer id;

    @NotBlank(message = "水果名不能为空")
    @Size(max = 100, message = "水果名不能超过100个字符")
    private String fruitName; // 对应数据库的 fruit_name

    @NotBlank(message = "推荐理由不能为空")
    @Size(max = 500, message = "推荐理由不能超过500个字符")
    private String reason;

    // 极其标准的 Get 和 Set
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getFruitName() { return fruitName; }
    public void setFruitName(String fruitName) { this.fruitName = fruitName == null ? null : fruitName.trim(); }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason == null ? null : reason.trim(); }
}