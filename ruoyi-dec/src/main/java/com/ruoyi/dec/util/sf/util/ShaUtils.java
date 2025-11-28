package com.ruoyi.dec.util.sf.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import sun.security.provider.SHA;

import java.security.MessageDigest;


public class ShaUtils {

    private static final Logger logger = LoggerFactory.getLogger(ShaUtils.class);

    private static SHA instance = new SHA();

    private ShaUtils() {
    }

    public static SHA getInstance() {
        return instance;
    }

    public static String sha1(String str) {
        return sha(str, "sha1");
    }

    public static String sha512(String str) {
        return sha(str, "sha-512");
    }

    /**
     * sha-1 加密
     *
     * @param str
     * @return
     */
    public static String sha(String str, String algorithm) {
        if (str == null || str.length() == 0) {
            return null;
        }
        char[] hexDigits = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

        try {
            MessageDigest mdTemp = MessageDigest.getInstance(algorithm);
            mdTemp.update(str.getBytes("UTF-8"));

            byte[] md = mdTemp.digest();
            int j = md.length;
            char buf[] = new char[j * 2];
            int k = 0;
            for (byte byte0 : md) {
                buf[k++] = hexDigits[byte0 >>> 4 & 0xf];
                buf[k++] = hexDigits[byte0 & 0xf];
            }
            return new String(buf);
        } catch (Exception e) {
            logger.info("sha 加密失败:{}", e);
            return null;
        }
    }
}
