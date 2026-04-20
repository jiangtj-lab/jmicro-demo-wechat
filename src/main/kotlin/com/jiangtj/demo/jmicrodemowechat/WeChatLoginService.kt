package com.jiangtj.demo.jmicrodemowechat

import cn.binarywang.wx.miniapp.api.WxMaService
import io.jsonwebtoken.Jwts
import me.chanjar.weixin.common.error.WxErrorException
import java.time.Instant
import java.time.temporal.ChronoUnit
import java.util.*

class WeChatLoginService(private val wxMaService: WxMaService) {

    fun login(code: String): String {
        val session = wxMaService.userService.getSessionInfo(code)
        val openid = session.openid
        return Jwts.builder()
            .subject(openid)
            .expiration(Date.from(Instant.now().plus(1, ChronoUnit.DAYS)))
            .signWith(HS256_KEY)
            .compact()
    }

}
