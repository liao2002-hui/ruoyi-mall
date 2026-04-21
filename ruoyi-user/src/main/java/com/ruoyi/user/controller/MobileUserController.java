/**
 * 文件名称: MobileUserController.java
 * 作者: Codex
 * 创建日期: 2026-04-09
 * 文件描述: 会员端登录、资料维护与收货地址接口控制器。
 */
package com.ruoyi.user.controller;

import com.ruoyi.common.core.web.controller.BaseController;
import com.ruoyi.common.core.web.domain.AjaxResult;
import com.ruoyi.common.log.annotation.Log;
import com.ruoyi.common.log.enums.BusinessType;
import com.ruoyi.user.domain.dto.AddressAddDTO;
import com.ruoyi.user.domain.dto.AddressUpdateDTO;
import com.ruoyi.user.domain.dto.MobileLoginDTO;
import com.ruoyi.user.domain.dto.MobileRegisterDTO;
import com.ruoyi.user.domain.dto.UserProfileUpdateDTO;
import com.ruoyi.user.domain.vo.AddressVO;
import com.ruoyi.user.domain.vo.MobileCaptchaVO;
import com.ruoyi.user.domain.vo.MobileLoginVO;
import com.ruoyi.user.domain.vo.UserProfileVO;
import com.ruoyi.user.service.IMobileLoginService;
import com.ruoyi.user.service.IMobileUserService;
import com.ruoyi.user.service.IUserAddressService;
import com.ruoyi.user.util.MobileSecurityUtils;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 移动端用户接口。
 *
 * 职责:
 * 1. 暴露会员端登录、注册、验证码接口。
 * 2. 暴露当前用户资料查询与更新接口。
 * 3. 暴露收货地址 CRUD 与默认地址设置接口。
 */
@RestController
@RequestMapping("/mobile/user")
public class MobileUserController extends BaseController
{
    @Autowired
    private IMobileLoginService mobileLoginService;

    @Autowired
    private IUserAddressService userAddressService;

    @Autowired
    private IMobileUserService mobileUserService;

    /**
     * 获取图形验证码。
     *
     * @return 包含验证码 uuid 和 base64 图片的响应
     */
    @GetMapping("/captcha")
    public AjaxResult getCaptcha()
    {
        MobileCaptchaVO captchaVO = mobileLoginService.getCaptchaImage();
        return success(captchaVO);
    }

    /**
     * 会员账号密码登录。
     *
     * @param loginDTO 登录请求参数
     * @return 登录成功后的 token 与用户摘要信息
     */
    @PostMapping("/login")
    public AjaxResult login(@Validated @RequestBody MobileLoginDTO loginDTO)
    {
        MobileLoginVO loginVO = mobileLoginService.loginByUsername(loginDTO);
        return success(loginVO);
    }

    /**
     * 会员注册并自动登录。
     *
     * @param registerDTO 注册请求参数
     * @return 注册成功后的 token 与用户摘要信息
     */
    @PostMapping("/register")
    public AjaxResult register(@Validated @RequestBody MobileRegisterDTO registerDTO)
    {
        MobileLoginVO loginVO = mobileLoginService.registerByUsername(registerDTO);
        return success(loginVO);
    }

    /**
     * 获取当前登录会员资料。
     *
     * @return 当前会员资料
     */
    @GetMapping("/profile")
    public AjaxResult getProfile()
    {
        UserProfileVO profile = mobileUserService.getProfile(MobileSecurityUtils.getUserId());
        return success(profile);
    }

    /**
     * 更新当前登录会员资料。
     *
     * @param dto 资料更新请求
     * @return 更新结果
     */
    @Log(title = "更新用户信息", businessType = BusinessType.UPDATE)
    @PutMapping("/profile")
    public AjaxResult updateProfile(@Validated @RequestBody UserProfileUpdateDTO dto)
    {
        return toAjax(mobileUserService.updateProfile(MobileSecurityUtils.getUserId(), dto));
    }

    /**
     * 获取当前会员的收货地址列表。
     *
     * @return 地址列表
     */
    @GetMapping("/addresses")
    public AjaxResult getAddresses()
    {
        List<AddressVO> list = userAddressService.getAddressList(MobileSecurityUtils.getUserId());
        return success(list);
    }

    /**
     * 新增收货地址。
     *
     * @param addressDTO 地址新增请求
     * @return 新增地址 ID
     */
    @Log(title = "添加收货地址", businessType = BusinessType.INSERT)
    @PostMapping("/addresses")
    public AjaxResult addAddress(@Validated @RequestBody AddressAddDTO addressDTO)
    {
        Long addressId = userAddressService.addAddress(MobileSecurityUtils.getUserId(), addressDTO);
        return success(addressId);
    }

    /**
     * 更新指定收货地址。
     *
     * @param id 地址 ID
     * @param addressDTO 地址更新请求
     * @return 更新结果
     */
    @Log(title = "更新收货地址", businessType = BusinessType.UPDATE)
    @PutMapping("/addresses/{id}")
    public AjaxResult updateAddress(@PathVariable("id") Long id, @Validated @RequestBody AddressUpdateDTO addressDTO)
    {
        return toAjax(userAddressService.updateAddress(MobileSecurityUtils.getUserId(), id, addressDTO));
    }

    /**
     * 删除指定收货地址。
     *
     * @param id 地址 ID
     * @return 删除结果
     */
    @Log(title = "删除收货地址", businessType = BusinessType.DELETE)
    @DeleteMapping("/addresses/{id}")
    public AjaxResult deleteAddress(@PathVariable("id") Long id)
    {
        return toAjax(userAddressService.deleteAddress(MobileSecurityUtils.getUserId(), id));
    }

    /**
     * 设置指定地址为默认地址。
     *
     * @param id 地址 ID
     * @return 更新结果
     */
    @Log(title = "设置默认收货地址", businessType = BusinessType.UPDATE)
    @PutMapping("/addresses/{id}/default")
    public AjaxResult setDefaultAddress(@PathVariable("id") Long id)
    {
        return toAjax(userAddressService.setDefaultAddress(MobileSecurityUtils.getUserId(), id));
    }

    /**
     * 获取短信验证码。
     *
     * @param phoneNumber 手机号
     * @return 短信验证码发送结果
     */
    @GetMapping("/sms/code/{phoneNumber}")
    public AjaxResult getVerificationCode(@PathVariable("phoneNumber") String phoneNumber)
    {
        String result = mobileLoginService.getVerificationCode(phoneNumber);
        return success(result);
    }
}
