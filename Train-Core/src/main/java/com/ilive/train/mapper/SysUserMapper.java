package com.ilive.train.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ilive.train.entity.SysUser;
import org.apache.ibatis.annotations.Mapper;

/**
 * 系统用户 Mapper
 *
 * @author group3
 * @since 2026/12/11
 */
@Mapper
public interface SysUserMapper extends BaseMapper<SysUser> {
}
