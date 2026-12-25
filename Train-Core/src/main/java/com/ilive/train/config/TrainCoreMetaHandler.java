package com.ilive.train.config;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.ilive.common.core.domain.BaseEntity;
import com.ilive.common.core.utils.MetaObjectHandlerUtil;
import com.ilive.train.base.utils.TokenUtil;
import org.apache.ibatis.reflection.MetaObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * [新增和更新]自动填充字段处理器，配合BaseEntity和MyBatisPlusConfig使用
 */
@Component
public class TrainCoreMetaHandler implements MetaObjectHandler {

    private final Logger logger = LoggerFactory.getLogger(TrainCoreMetaHandler.class);
    @Autowired
    private TokenUtil tokenUtil;

    @Override
    public void insertFill(MetaObject metaObject) {
        try {
            // 获取原始对象
            Object originalObject = metaObject.getOriginalObject();

            // 判断是否继承自BaseEntity
            if (originalObject instanceof BaseEntity) {
                // 检查createdBy字段是否已有值
                Object createdBy = metaObject.getValue("createdBy");
                if (createdBy != null && !"".equals(createdBy.toString())) {
                    // createBy已有值，不进行自动填充
                    logger.debug("createdBy字段已有值，跳过自动填充");
                    MetaObjectHandlerUtil.insertFill(TrainCoreMetaHandler.this, metaObject,createdBy.toString());
                    return;
                }
            }

            // 执行自动填充
            MetaObjectHandlerUtil.insertFill(TrainCoreMetaHandler.this, metaObject, tokenUtil.getCurentUserName());
        } catch (Exception e) {
            logger.info("获取当前登陆人失败" + e.getMessage());
            MetaObjectHandlerUtil.insertFill(TrainCoreMetaHandler.this, metaObject, null);
        }
    }

    @Override
    public void updateFill(MetaObject metaObject) {
        try {
            // 获取原始对象
            Object originalObject = metaObject.getOriginalObject();

            // 判断是否继承自BaseEntity
            if (originalObject instanceof BaseEntity) {
                // 检查createdBy字段是否已有值
                Object lastModifiedBy = metaObject.getValue("lastModifiedBy");
                if (lastModifiedBy != null && !"".equals(lastModifiedBy.toString())) {
                    // createBy已有值，不进行自动填充
                    logger.debug("lastModifiedBy字段已有值，跳过自动填充");
                    MetaObjectHandlerUtil.updateFill(TrainCoreMetaHandler.this, metaObject,lastModifiedBy.toString());
                    return;
                }
            }

            MetaObjectHandlerUtil.updateFill(TrainCoreMetaHandler.this, metaObject, tokenUtil.getCurentUserName());
        } catch (Exception e) {
            logger.info("获取当前登陆人失败" + e.getMessage());
            MetaObjectHandlerUtil.updateFill(TrainCoreMetaHandler.this, metaObject, null);
        }
    }

}
