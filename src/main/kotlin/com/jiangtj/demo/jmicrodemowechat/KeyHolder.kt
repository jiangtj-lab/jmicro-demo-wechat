package com.jiangtj.demo.jmicrodemowechat

import io.jsonwebtoken.Jwts
import javax.crypto.SecretKey


var HS256_KEY: SecretKey = Jwts.SIG.HS256.key().build()
