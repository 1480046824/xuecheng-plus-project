package com.xuecheng.checkcode.service.impl;


import com.xuecheng.checkcode.service.CheckCodeService;
import org.springframework.stereotype.Component;

import java.util.Random;

/**
 * <p>
 * 数字字母随机生成器
 * </P>
 *
 * @author BxSmecta
 * @since 2024/7/13
 */
@Component("NumberLetterCheckCodeGenerator")
public class NumberLetterCheckCodeGenerator implements CheckCodeService.CheckCodeGenerator {
    @Override
    public String generate(int length) {
        StringBuilder result = new StringBuilder();
        String str = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random random = new Random();
        for (int i = 0; i < length; i++) {
            int index = random.nextInt(str.length());
            result.append(str.charAt(index));
        }
        return result.toString();
    }
}
