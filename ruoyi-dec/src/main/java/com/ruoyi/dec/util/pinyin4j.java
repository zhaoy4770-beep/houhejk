package com.ruoyi.dec.util;
import net.sourceforge.pinyin4j.PinyinHelper;

public class pinyin4j {
    public static String getFirstLetter(String chinese) {
        StringBuilder pinyin = new StringBuilder();
        for (int i = 0; i < chinese.length(); i++) {
            char ch = chinese.charAt(i);
            if (Character.toString(ch).matches("[\\u4e00-\\u9fa5]+")) { // 判断是否为中文字符
                String[] pinyinArray = PinyinHelper.toHanyuPinyinStringArray(ch);
                if (pinyinArray != null) {
                    pinyin.append(pinyinArray[0].charAt(0)); // 获取拼音的首字母
                }
            } else {
                pinyin.append(ch); // 非中文字符保持不变
            }
        }
        return pinyin.toString().toUpperCase();
    }




}
