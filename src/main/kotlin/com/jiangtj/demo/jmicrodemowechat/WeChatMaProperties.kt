package com.jiangtj.demo.jmicrodemowechat

import org.springframework.boot.context.properties.ConfigurationProperties

/**
 * @author [Binary Wang](https://github.com/binarywang)
 */
@ConfigurationProperties(prefix = "wx.miniapp")
data class WeChatMaProperties(
    /**
     * 设置微信小程序的appid
     */
    var appid: String? = null,

    /**
     * 设置微信小程序的Secret
     */
    var secret: String? = null,

    /**
     * 设置微信小程序消息服务器配置的token
     */
    var token: String? = null,

    /**
     * 设置微信小程序消息服务器配置的EncodingAESKey
     */
    var aesKey: String? = null,

    /**
     * 消息格式，XML或者JSON
     */
    var msgDataFormat: String? = null
)
