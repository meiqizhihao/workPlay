package com.vcard.controller;

import com.vcard.entity.Resume;
import com.vcard.entity.User;
import com.vcard.service.ResumeService;
import com.vcard.service.UserService;
import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/resume")
public class ResumeController {
    
    @Autowired
    private ResumeService resumeService;
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/my")
    public ResponseEntity<?> getUserResumes(Authentication authentication) {
        String username = authentication.getName();
        User user = userService.findByUsername(username);
        List<Resume> resumes = resumeService.getUserResumes(user.getId());
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", resumes);
        response.put("count", resumes.size());
        
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/create")
    public ResponseEntity<?> createResume(@Valid @RequestBody Resume resume, 
                                         Authentication authentication) {
        try {
            String username = authentication.getName();
            User user = userService.findByUsername(username);
            
            Resume createdResume = resumeService.createResume(resume, user);
            
            // 创建简化的响应对象，避免循环引用
            Map<String, Object> resumeData = new HashMap<>();
            resumeData.put("id", createdResume.getId());
            resumeData.put("title", createdResume.getTitle());
            resumeData.put("uniqueUrl", createdResume.getUniqueUrl());
            resumeData.put("createdAt", createdResume.getCreatedAt());
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "简历创建成功");
            response.put("data", resumeData);
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", "创建简历失败: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateResume(@PathVariable Long id, 
                                         @Valid @RequestBody Resume resume,
                                         Authentication authentication) {
        try {
            String username = authentication.getName();
            User user = userService.findByUsername(username);
            
            if (!resumeService.isResumeOwner(id, user.getId())) {
                Map<String, Object> response = new HashMap<>();
                response.put("success", false);
                response.put("message", "无权修改此简历");
                return ResponseEntity.badRequest().body(response);
            }
            
            resume.setId(id);
            Resume updatedResume = resumeService.updateResume(resume);
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "简历更新成功");
            response.put("data", updatedResume);
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", "更新简历失败: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteResume(@PathVariable Long id, 
                                         Authentication authentication) {
        try {
            String username = authentication.getName();
            User user = userService.findByUsername(username);
            
            if (!resumeService.isResumeOwner(id, user.getId())) {
                Map<String, Object> response = new HashMap<>();
                response.put("success", false);
                response.put("message", "无权删除此简历");
                return ResponseEntity.badRequest().body(response);
            }
            
            resumeService.deleteResume(id);
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "简历删除成功");
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", "删除简历失败: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    @GetMapping("/public/{uniqueUrl}")
    public ResponseEntity<?> getPublicResume(@PathVariable String uniqueUrl) {
        Resume resume = resumeService.getResumeByUrl(uniqueUrl);
        
        if (resume == null) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", "简历不存在");
            return ResponseEntity.notFound().build();
        }
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", resume);
        
        return ResponseEntity.ok(response);
    }
}