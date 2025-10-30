package com.vcard.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.vcard.entity.Resume;
import com.vcard.entity.User;
import com.vcard.mapper.ResumeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class ResumeService {
    
    @Autowired
    private ResumeMapper resumeMapper;
    
    public Resume createResume(Resume resume, User user) {
        resume.setUserId(user.getId());
        
        // 调用实体的beforeInsert方法设置默认值
        resume.beforeInsert();
        
        // 确保URL唯一
        String baseUrl = resume.getUniqueUrl();
        if (baseUrl == null || baseUrl.trim().isEmpty()) {
            // 如果用户没有提供自定义URL，使用自动生成的URL
            baseUrl = "resume-" + System.currentTimeMillis() + "-" + (int)(Math.random() * 1000);
        }
        
        String uniqueUrl = baseUrl;
        int counter = 1;
        
        while (existsByUniqueUrl(uniqueUrl)) {
            uniqueUrl = baseUrl + "-" + counter;
            counter++;
        }
        
        resume.setUniqueUrl(uniqueUrl);
        resumeMapper.insert(resume);
        return resume;
    }
    
    @Cacheable(value = "resumes", key = "#userId")
    public List<Resume> getUserResumes(Long userId) {
        QueryWrapper<Resume> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId)
                   .orderByDesc("created_at");
        return resumeMapper.selectList(queryWrapper);
    }
    
    @Cacheable(value = "resume", key = "#id")
    public Resume getResumeById(Long id) {
        return resumeMapper.selectById(id);
    }
    
    @Cacheable(value = "resume", key = "#uniqueUrl")
    public Resume getResumeByUrl(String uniqueUrl) {
        QueryWrapper<Resume> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("unique_url", uniqueUrl);
        return resumeMapper.selectOne(queryWrapper);
    }
    
    @CacheEvict(value = {"resumes", "resume"}, allEntries = true)
    public Resume updateResume(Resume resume) {
        resume.beforeUpdate();
        resumeMapper.updateById(resume);
        return resume;
    }
    
    @CacheEvict(value = {"resumes", "resume"}, allEntries = true)
    public void deleteResume(Long id) {
        resumeMapper.deleteById(id);
    }
    
    public boolean isResumeOwner(Long resumeId, Long userId) {
        Resume resume = resumeMapper.selectById(resumeId);
        return resume != null && resume.getUserId().equals(userId);
    }
    
    public Long countUserResumes(Long userId) {
        QueryWrapper<Resume> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId);
        return resumeMapper.selectCount(queryWrapper);
    }
    
    // 检查URL是否已存在
    private boolean existsByUniqueUrl(String uniqueUrl) {
        QueryWrapper<Resume> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("unique_url", uniqueUrl);
        return resumeMapper.selectCount(queryWrapper) > 0;
    }

    // 管理后台专用方法
    public List<Resume> getAllResumes() {
        QueryWrapper<Resume> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByDesc("created_at");
        return resumeMapper.selectList(queryWrapper);
    }

    public long getResumeCount() {
        return resumeMapper.selectCount(new QueryWrapper<>());
    }

    public long getActiveResumeCount() {
        QueryWrapper<Resume> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("status", 1); // 假设状态1为活跃
        return resumeMapper.selectCount(queryWrapper);
    }

    public List<Map<String, Object>> getRecentActivities() {
        // 模拟最近活动数据
        List<Map<String, Object>> activities = new ArrayList<>();
        
        Map<String, Object> activity1 = new HashMap<>();
        activity1.put("id", 1);
        activity1.put("type", "resume_created");
        activity1.put("description", "新简历创建");
        activity1.put("timestamp", new Date());
        activity1.put("user", "张三");
        activities.add(activity1);
        
        Map<String, Object> activity2 = new HashMap<>();
        activity2.put("id", 2);
        activity2.put("type", "user_registered");
        activity2.put("description", "新用户注册");
        activity2.put("timestamp", new Date(System.currentTimeMillis() - 3600000));
        activity2.put("user", "李四");
        activities.add(activity2);
        
        return activities;
    }
}