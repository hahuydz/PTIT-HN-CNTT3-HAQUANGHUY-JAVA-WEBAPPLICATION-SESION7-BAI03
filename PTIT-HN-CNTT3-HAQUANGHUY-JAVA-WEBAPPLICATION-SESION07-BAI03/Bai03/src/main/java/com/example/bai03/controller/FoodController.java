package com.example.bai03.controller;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.example.bai03.model.entity.Food;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.*;

@Controller
@RequestMapping("/food")
public class FoodController {

    private static final List<Food> foodList = new ArrayList<>();

    @Autowired
    private Cloudinary cloudinary;

    // ✅ Hiển thị form
    @GetMapping("/add")
    public String showForm() {
        return "add-food";
    }

    // ✅ Xử lý thêm món
    @PostMapping("/add")
    public String addFood(
            @RequestParam("name") String name,
            @RequestParam("price") double price,
            @RequestParam("category") String category,
            @RequestParam("image") MultipartFile file,
            Model model
    ) {

        // ❌ Check file rỗng
        if (file.isEmpty()) {
            model.addAttribute("error", "Vui lòng chọn ảnh!");
            return "add-food";
        }

        // ❌ Check định dạng
        String fileName = file.getOriginalFilename();
        if (fileName == null ||
                !(fileName.endsWith(".jpg") || fileName.endsWith(".png") || fileName.endsWith(".jpeg"))) {
            model.addAttribute("error", "Chỉ chấp nhận file ảnh (.jpg, .png, .jpeg)");
            return "add-food";
        }

        // ❌ Check giá
        if (price < 0) {
            model.addAttribute("error", "Giá phải >= 0");
            return "add-food";
        }

        try {
            // ✅ Upload Cloudinary
            Map uploadResult = cloudinary.uploader().upload(
                    file.getBytes(),
                    ObjectUtils.emptyMap()
            );

            // 👉 Lấy URL ảnh
            String imageUrl = uploadResult.get("secure_url").toString();

            // ✅ Tạo Food
            Food food = new Food(name, price, category, imageUrl);

            // ✅ Lưu list
            foodList.add(food);

            // ✅ Log
            System.out.println("=== MÓN VỪA THÊM ===");
            System.out.println("Tên: " + name);
            System.out.println("Giá: " + price);
            System.out.println("Danh mục: " + category);
            System.out.println("Ảnh: " + imageUrl);
            System.out.println("Tổng món: " + foodList.size());

            model.addAttribute("message", "Thêm thành công!");

        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("error", "Upload Cloudinary thất bại!");
        }

        return "add-food";
    }

    // ✅ (OPTIONAL) Hiển thị list món
    @GetMapping("/list")
    public String listFood(Model model) {
        model.addAttribute("foods", foodList);
        return "food-list";
    }
}