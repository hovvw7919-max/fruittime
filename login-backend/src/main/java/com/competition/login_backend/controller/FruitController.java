package com.competition.login_backend.controller;
import org.springframework.web.bind.annotation.*;
import com.competition.login_backend.entity.ApiCode;
import com.competition.login_backend.entity.ApiResponse;
import com.competition.login_backend.entity.Fruit;
import com.competition.login_backend.mapper.FruitMapper;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.multipart.MultipartFile; // 👈 文件的专属类型
import org.springframework.web.bind.annotation.RequestParam; // 确保顶部有这个导入
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID; // 👈 用来生成绝不重复的乱码名字
@RestController
@RequestMapping("/fruit")
@org.springframework.validation.annotation.Validated
public class FruitController {

    @Autowired
    private FruitMapper fruitMapper;

    @GetMapping("/all")
    public ApiResponse<List<Fruit>> getAllFruits() {
        return ApiResponse.success(fruitMapper.findAll());
    }

    // 💡 终极进化：同时接收文本数据和文件！
    @PostMapping("/add")
    public ApiResponse<String> addFruit(@Valid Fruit fruit, @RequestParam("imageFile") MultipartFile file) {

        // 1. 先处理图片上传
        if (!file.isEmpty()) {
            try {
                // 获取图片原本的名字 (比如: 我的葡萄.jpg)
                String originalName = file.getOriginalFilename();
                if (originalName == null || !originalName.contains(".")) {
                    return ApiResponse.error(ApiCode.BAD_REQUEST, "图片文件名不合法");
                }
                // 切割出后缀名 (比如: .jpg)
                String suffix = originalName.substring(originalName.lastIndexOf("."));
                // 🪄 魔法：用 UUID 生成一个绝对不会重复的 32 位乱码名，防止新图覆盖老图！
                String newFileName = UUID.randomUUID().toString() + suffix;

                // 找到你项目里的 static/images 绝对路径
                String path = System.getProperty("user.dir") + "/src/main/resources/static/images/";
                File dir = new File(path);
                if (!dir.exists()) dir.mkdirs(); // 如果没建 images 文件夹，系统自动帮你建

                // 把前端传来的图片，正式保存到你的电脑硬盘里！
                file.transferTo(new File(path + newFileName));

                // 把这个高级的乱码名字塞进水果的信息里，准备存入数据库
                fruit.setImageUrl(newFileName);

            } catch (IOException e) {
                e.printStackTrace();
                return ApiResponse.error(ApiCode.SERVER_ERROR, "图片保存失败");
            }
        } else {
            // 如果店长忘了传图，给个默认图防崩
            fruit.setImageUrl("default.jpg");
        }

        // 2. 图片存好后，让搬运工把所有信息写进数据库账本
        fruitMapper.insertFruit(fruit);
        return ApiResponse.success("进货成功", "图片已上传，水果已入库");
    }

    // 👇 新增：当前端传来 DELETE 请求和水果 ID 时，执行销毁操作！
    @DeleteMapping("/delete/{id}")
    public ApiResponse<String> deleteFruit(@PathVariable @Min(value = 1, message = "水果ID必须大于0") Integer id) {
        fruitMapper.deleteFruit(id);
        return ApiResponse.success("下架成功", null);
    }

    // 👇 新增：专供懒加载的分页接口
    @GetMapping("/page")
    public ApiResponse<List<Fruit>> getFruitsByPage(
            @RequestParam(defaultValue = "1") @Min(value = 1, message = "页码必须大于0") int page,  // 默认第1页
            @RequestParam(defaultValue = "4") @Min(value = 1, message = "每页数量必须大于0") int size) { // 默认每次拿4个

        // 计算公式：如果要第 2 页，每次拿 4 个，就要跳过前面 (2-1)*4 = 4 个
        int offset = (page - 1) * size;
        return ApiResponse.success(fruitMapper.findByPage(offset, size));
    }
    // 👇 新增：前端只要访问这个接口，就执行 +1 魔法
    @PostMapping("/like/{id}")
    public ApiResponse<String> likeFruit(@PathVariable @Min(value = 1, message = "水果ID必须大于0") Integer id) {
        fruitMapper.incrementLikes(id);
        return ApiResponse.success("点赞成功", null);
    }
    // 👇 新增：处理修改请求
    @PostMapping("/update")
    public ApiResponse<String> updateFruit(@Valid Fruit fruit) {
        // 这里的 fruit 对象会自动装载前端传来的 id, name, variety 等新数据
        fruitMapper.updateFruitText(fruit);
        return ApiResponse.success("资料修改成功", null);
    }
}
