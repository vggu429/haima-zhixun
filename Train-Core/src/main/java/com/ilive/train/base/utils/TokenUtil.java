package com.ilive.train.base.utils;

import com.alibaba.fastjson.JSON;
import com.ilive.common.api.domain.dto.buser.LoginUserWrapExpandDTO;
import com.ilive.common.api.domain.dto.cuser.CuserDTO;
import com.ilive.common.api.domain.dto.cuser.TokenDTO;
import com.ilive.common.api.domain.dto.others.CurrentUser;
import com.ilive.common.core.constant.RedisKeyConstant;
import com.ilive.common.core.context.TenantContextHolder;
import com.ilive.common.core.domain.OutVo;
import com.ilive.common.core.enums.ResponseEnum;
import com.ilive.common.core.exception.BizException;
import com.ilive.common.core.utils.RedisUtils;
import com.ilive.common.core.utils.RequestUtil;
import com.ilive.common.core.utils.StringUtil;
import com.ilive.train.base.constant.CommonConstant;
import com.ilive.train.fegin.BuserFeign;
import com.ilive.train.fegin.CuserFeign;
import org.apache.commons.codec.digest.DigestUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * token工具类
 */
@Component
public class TokenUtil {

    private static final Logger log = LoggerFactory.getLogger(TokenUtil.class);

    @Autowired
    private CuserFeign cuserFeign;
    @Autowired
    private BuserFeign buserFeign;
    @Autowired
    private RedisUtils redisUtils;

    /**
     * 获取当前登录人ID
     * @return 用户ID
     */
    public Long getCurentUserId() {
        return getCurrentUser() == null ? null : getCurrentUser().getId();
    }

    /**
     * 获取当前登录人登录名
     * @return 用户登录名
     */
    public String getCurentUserName() {
        return getCurrentUser() == null ? null : getCurrentUser().getUserName();
    }

    /**
     * 获取当前登录人租户ID
     * @return 用户租户ID
     */
    public Long getCurentUserSaasId() {
        return getCurrentUser() == null ? null : getCurrentUser().getSaasId();
    }

    /**
     * 获取当前登录用户信息
     * @return
     */
    public CurrentUser getCurrentUser() {
        if (RequestUtil.getUserType(null).equals(CommonConstant.BUSER)) {
            LoginUserWrapExpandDTO buserInfo = getBuserInfoByToken();
            if (buserInfo == null) return null;
            CurrentUser currentUser = new CurrentUser();
            currentUser.setId(buserInfo.getUser().getId());
            currentUser.setUserName(buserInfo.getUser().getName());
            currentUser.setNickName(buserInfo.getUser().getNickName());
            currentUser.setSaasId(buserInfo.getUser().getSaasId());
            currentUser.setPhone(buserInfo.getUser().getPhone());
            currentUser.setOrgCode(buserInfo.getUser().getOrgCode());
            currentUser.setOrgName(buserInfo.getOrgInfo().getOrgName());
            currentUser.setRoles(buserInfo.getRoles());
            return currentUser;
        } else if (RequestUtil.getUserType(null).equals(CommonConstant.CUSER)) {
            CuserDTO cuserInfo = getCuserInfoByToken();
            if (cuserInfo == null) return null;
            CurrentUser currentUser = new CurrentUser();
            currentUser.setId(cuserInfo.getId());
            currentUser.setUserName(cuserInfo.getUserName());
            currentUser.setNickName(cuserInfo.getNickName());
            currentUser.setSaasId(cuserInfo.getSaasId());
            currentUser.setPhone(cuserInfo.getPhone());
            return currentUser;
        }
        return null;
    }

    /**
     * 如果请求header中同时有accesstoken和userType才获取当前用户，否则返回null
     * 适用于不需要强制登录的接口
     */
    public CurrentUser getCurrentUserIfTokenPresent() {
        String accessToken = RequestUtil.getAccessToken();
        String userType = RequestUtil.getUserType(null);
        if (StringUtil.isEmpty(accessToken) || StringUtil.isEmpty(userType)) {
            return null;
        }
        return getCurrentUser();
    }

    /**
     * 如果请求header中有accesstoken才获取当前用户租户ID，否则返回null
     */
    public Long getCurentUserSaasIdIfTokenPresent() {
        CurrentUser currentUser = getCurrentUserIfTokenPresent();
        return currentUser == null ? null : currentUser.getSaasId();
    }

    private LoginUserWrapExpandDTO getBuserInfoByToken() {
        // 获取当前登录人缓存Key及Feign调用前删除上下文中的saasId，避免header值改变
        TenantContextHolder.clearSaasId();
        if (!RequestUtil.getUserType(null).equals(CommonConstant.BUSER)) {
            throw new BizException("不支持的用户归属类型");
        }
        String accessToken = RequestUtil.getAccessToken();
        if (StringUtil.isEmpty(accessToken)) {
            throw new BizException("token不能为空");
        }
        LoginUserWrapExpandDTO buser;
        String buserInfoKey = RedisKeyConstant.getServiceBuserInfoKey("train:core", DigestUtils.md5Hex(accessToken));
        try {
            //获取当前服务缓存中的用户信息
            buser = null;
//            buser = redisUtils.get(buserInfoKey);
            log.info("train-core服务缓存获取当前B端登陆人：" + JSON.toJSONString(buser));
            if (buser == null) {
                //去buser中拿（仅调用一次；失败后不再二次重试，由上层按匿名兜底处理）
                buser = getBuserInfo(buserInfoKey);
            }
        } catch (Exception e) {
            log.warn("train-core获取当前B端登陆人失败，按匿名占位处理：{}", e.getMessage());
            return null;
        }
        return buser;
    }

    private CuserDTO getCuserInfoByToken() {
        // 获取当前登录人缓存Key及Feign调用前删除上下文中的saasId，避免header值改变
        TenantContextHolder.clearSaasId();
        if (!RequestUtil.getUserType(null).equals(CommonConstant.CUSER)) {
            throw new BizException("不支持的用户归属类型");
        }
        String accessToken = RequestUtil.getAccessToken();
        if (StringUtil.isEmpty(accessToken)) {
            throw new BizException("token不能为空");
        }
        CuserDTO cuser;
        String cuserInfoKey = RedisKeyConstant.getServiceCuserInfoKey("train:core", DigestUtils.md5Hex(accessToken));
        try {
            //获取当前服务缓存中的用户信息
            cuser = redisUtils.get(cuserInfoKey);
            log.info("train-core服务缓存获取当前C端登陆人：" + JSON.toJSONString(cuser));
            if (cuser == null) {
                //去cuser中拿
                cuser = getCuserInfo(cuserInfoKey);
            }
        } catch (Exception e) {
            //去cuser中拿
            cuser = getCuserInfo(cuserInfoKey);
        }
        return cuser;
    }

    /**
     * 根据token获取buser服务中的用户信息并存入当前服务缓存
     * @param buserInfoKey 当前服务缓存Key
     * @return LoginUserWrapExpandDTO
     */
    private LoginUserWrapExpandDTO getBuserInfo(String buserInfoKey) {
        OutVo<LoginUserWrapExpandDTO> res = buserFeign.getUserInfoByToken();
        if (!ResponseEnum.SUCCESS.toString().equals(res.getCode())) {
            throw new BizException("buser接口调用失败："+res.getMsg());
        }
        LoginUserWrapExpandDTO buser = res.getData();
        if (buser == null) {
            throw new BizException("token失效，无法再使用");
        }
        log.info("buser用token获取当前登陆人：" + JSON.toJSONString(buser));
        Long expires = 7200l;
        if (buser.getExpires() != null) {
            expires = buser.getExpires();
        }
        try {
            //拿到后存入当前服务redis
            redisUtils.set(buserInfoKey, buser, expires);
        } catch (Exception e) {
            log.error("当前服务缓存B端用户数据失败："+e.getMessage());
        }
        return buser;
    }

    /**
     * 根据token获取cuser服务中的用户信息并存入当前服务缓存
     * @param cuserInfoKey 当前服务缓存Key
     * @return CUserDTO
     */
    private CuserDTO getCuserInfo(String cuserInfoKey) {
        TokenDTO token = new TokenDTO();
        token.setToken(RequestUtil.getAccessToken());
        OutVo<CuserDTO> cuserByToken = cuserFeign.getCuserByToken(token);
        if (!ResponseEnum.SUCCESS.toString().equals(cuserByToken.getCode())) {
            throw new BizException("cuser接口调用失败："+cuserByToken.getMsg());
        }
        CuserDTO cuser = cuserByToken.getData();
        if (cuser == null) {
            throw new BizException("token失效，无法再使用");
        }
        log.info("cuser用token获取当前登陆人：" + JSON.toJSONString(cuser));
        Long expires = 7200L;
        if (cuser.getExpires() != null) {
            expires = cuser.getExpires();
        }
        try {
            //拿到后存入当前服务redis
            redisUtils.set(cuserInfoKey, cuser, expires);
        } catch (Exception e) {
            log.error("当前服务缓存C端用户数据失败："+e.getMessage());
        }
        return cuser;
    }

}
