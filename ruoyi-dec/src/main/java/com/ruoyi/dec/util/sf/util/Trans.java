package com.ruoyi.dec.util.sf.util;

import java.io.BufferedInputStream;
import java.io.FileInputStream;

/**
 * Class Description
 *
 * @author zhangqian
 * @date 2022/1/14
 */
public class Trans {
    public static void main(String[] args) throws Exception {
        StringBuffer sb = new StringBuffer();
        FileInputStream fis = new FileInputStream("F:/test.png");
        BufferedInputStream bis = new BufferedInputStream(fis);
        java.io.ByteArrayOutputStream bos = new java.io.ByteArrayOutputStream();
        byte[] buff = new byte[1024];
        int len = 0;
        while ((len = fis.read(buff)) != -1) {
            bos.write(buff, 0, len);
        }
// 得到图片的字节数组
        byte[] result = bos.toByteArray();
        System.out.println(byte2HexStr(result));
// 字节数组转成十六进制
//        String str = byte2HexStr(result);
    }

    /*
    * 将十六进制串保存到txt文件中
    /
    PrintWriter pw = new PrintWriter(
    new FileWriter("f:/aaa.txt"));
    pw.println(str);
    pw.close(); }
    /
    * 实现字节数组向十六进制的转换方法一
    */
    public static String byte2HexStr(byte[] b) {
        String hs = "";
        String stmp = "";
        for (int n = 0; n < b.length; n++) {
            stmp = (Integer.toHexString(b[n] & 0XFF));
            if (stmp.length() == 1)
                hs = hs + "0" + stmp;
            else
                hs = hs + stmp;
        }
        return hs.toUpperCase();
    }

    private static byte uniteBytes(String src0, String src1) {
        byte b0 = Byte.decode("0x" + src0).byteValue();
        b0 = (byte) (b0 << 4);
        byte b1 = Byte.decode("0x" + src1).byteValue();
        byte ret = (byte) (b0 | b1);
        return ret;
    }
}
