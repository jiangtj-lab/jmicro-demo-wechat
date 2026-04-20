package com.jiangtj.demo.jmicrodemowechat

import com.jiangtj.micro.auth.AuthRequestAttributes
import com.jiangtj.micro.auth.context.AuthContext
import com.jiangtj.micro.auth.context.AuthContextConverter
import com.jiangtj.micro.auth.context.AuthRequest
import com.jiangtj.micro.auth.context.Subject
import io.jsonwebtoken.Claims
import io.jsonwebtoken.Jwts

class WeChatAuthContextConverter : AuthContextConverter {

    override fun convert(request: AuthRequest): AuthContext? {
        val headers = request.getHeaders(AuthRequestAttributes.TOKEN_HEADER_NAME)
        if (headers.size != 1) {
            return null
        }
        val token = headers.first()
        val jwt = token.removePrefix(AuthRequestAttributes.TOKEN_HEADER_PREFIX)
        val payload: Claims = Jwts.parser()
            .verifyWith(HS256_KEY)
            .build()
            .parseSignedClaims(jwt)
            .getPayload()
        return AuthContext.create(
            Subject.builder()
                .id(payload.subject)
                .type("wechat-mini")
                .build()
        )
    }
}
