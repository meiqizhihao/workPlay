package com.vcard.entity;

import com.baomidou.mybatisplus.annotation.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("resumes")
public class Resume implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    
    @NotBlank(message = "简历标题不能为空")
    @Size(max = 100, message = "简历标题长度不能超过100个字符")
    private String title;
    
    @TableField("unique_url")
    private String uniqueUrl;
    
    @TableField("about_me_content")
    private String aboutMeContent;
    
    @TableField("resume_content")
    private String resumeContent;
    
    @TableField("portfolio_content")
    private String portfolioContent;
    
    @TableField("blog_content")
    private String blogContent;
    
    @TableField("contact_content")
    private String contactContent;
    
    @TableField("show_about_me")
    private Boolean showAboutMe = true;
    
    @TableField("show_resume")
    private Boolean showResume = true;
    
    @TableField("show_portfolio")
    private Boolean showPortfolio = true;
    
    @TableField("show_blog")
    private Boolean showBlog = true;
    
    @TableField("show_contact")
    private Boolean showContact = true;
    
    @TableField("created_at")
    private LocalDateTime createdAt;
    
    @TableField("updated_at")
    private LocalDateTime updatedAt;
    
    @TableField("user_id")
    private Long userId;
    
    // 生成唯一URL的方法
    private String generateUniqueUrl() {
        return "resume-" + System.currentTimeMillis() + "-" + (int)(Math.random() * 1000);
    }
    
    // 在保存前设置默认值
    public void beforeInsert() {
        if (this.createdAt == null) {
            this.createdAt = LocalDateTime.now();
        }
        if (this.updatedAt == null) {
            this.updatedAt = LocalDateTime.now();
        }
        if (this.uniqueUrl == null || this.uniqueUrl.trim().isEmpty()) {
            this.uniqueUrl = generateUniqueUrl();
        }
    }
    
    // 在更新前更新时间戳
    public void beforeUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}