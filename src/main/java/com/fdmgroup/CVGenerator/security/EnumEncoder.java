package com.fdmgroup.CVGenerator.security;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import java.util.Base64;
/*
not used right now. may be of use when implementing en- AND decoding security questions
 */
public class EnumEncoder {

    public static String encodeString(String toEncode){
        return Base64.getEncoder().encode(toEncode.getBytes()).toString();
    }

    public static  String decodeString(String toDecode) {
        return Base64.getDecoder().decode(toDecode).toString();
    }

}
