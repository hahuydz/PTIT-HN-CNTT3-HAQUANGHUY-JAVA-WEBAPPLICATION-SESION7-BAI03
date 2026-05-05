package com.example.bai03.config;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CloudinaryConfig {

    @Bean
    public Cloudinary cloudinary() {
        return new Cloudinary(ObjectUtils.asMap(
                "cloud_name", "dnjubw5ta",
                "api_key", "935313977588617",
                "api_secret", "n2LnbtZrXnAZdl11u8cvMCyy-F4"
        ));
    }
}