package com.jiangtj.demo.jmicrodemowechat

import cn.binarywang.wx.miniapp.api.WxMaService
import cn.binarywang.wx.miniapp.api.impl.WxMaServiceImpl
import cn.binarywang.wx.miniapp.config.impl.WxMaDefaultConfigImpl
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
@EnableConfigurationProperties(WeChatMaProperties::class)
class WeChatAuthContextAutoConfiguration {

    @Bean
    fun wxMaService(properties: WeChatMaProperties): WxMaService {
        val config = WxMaDefaultConfigImpl()
        config.setAppid(properties.appid)
        config.secret = properties.secret
        config.setToken(properties.token)
        config.aesKey = properties.aesKey
        config.msgDataFormat = properties.msgDataFormat
        val maService: WxMaService = WxMaServiceImpl()
        maService.wxMaConfig = config
        return maService
    }

    @Bean
    fun weChatLoginService(wxMaService: WxMaService): WeChatLoginService {
        return WeChatLoginService(wxMaService)
    }

    @Bean
    fun weChatAuthContextConverter(): WeChatAuthContextConverter {
        return WeChatAuthContextConverter()
    }
}
