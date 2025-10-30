package com.vcard.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.vcard.entity.Resume;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ResumeMapper extends BaseMapper<Resume> {
    
    /**
     * 根据用户ID查找简历列表
     */
    List<Resume> findByUserIdOrderByCreatedAtDesc(@Param("userId") Long userId);
    
    /**
     * 根据唯一URL查找简历
     */
    Resume findByUniqueUrl(@Param("uniqueUrl") String uniqueUrl);
    
    /**
     * 检查URL是否已存在
     */
    boolean existsByUniqueUrl(@Param("uniqueUrl") String uniqueUrl);
    
    /**
     * 根据用户ID统计简历数量
     */
    Long countByUserId(@Param("userId") Long userId);
}