package com.xuecheng.base.valid;


import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 注意：
 * 静态方法都是数据格式校验
 * 动态方法都是数据内容校验
 */
@Component
public class DataValidate {

    /**
     * 自定义格式校验
     *
     * @param value   校验数据
     * @param pattern 校验的具体格式
     * @return 返回true格式正确 ，返回false格式错误
     */
    public static boolean isValidPattern(String value, String pattern) {
        //绑定匹配模式
        Pattern pattern1 = Pattern.compile(pattern);
        //具体的匹配
        Matcher matcher = pattern1.matcher(value);
        if (!matcher.matches()) {
            return false;
        }
        return true;
    }

    /**
     * 校验不超过当前时间
     *
     * @param inputTimestamp 校验数据
     * @return 返回true数据正确 ，返回false数据错误
     */
    public static boolean isValidTimestamp(Timestamp inputTimestamp) {
        Timestamp currentTimestamp = new Timestamp(Instant.now().toEpochMilli());
        return inputTimestamp.before(currentTimestamp) || inputTimestamp.equals(currentTimestamp);
    }


    /**
     * 校验不超过当前时间
     *
     * @param inputTimestamp 校验数据
     * @return 返回true数据正确 ，返回false数据错误
     */
    public static boolean isValidLocalDateTime(LocalDateTime inputTimestamp) {
        LocalDateTime now = LocalDateTime.now();
        return inputTimestamp != null && inputTimestamp.compareTo(now) <=0;
    }

    /**
     * 电话号格式校验
     *
     * @param iphoneNum 校验数据
     * @return 返回true格式正确 ，返回false格式错误
     */
    public static boolean isValidIphoneNum(String iphoneNum) {
        return isValidPattern(iphoneNum, "^1[34578]\\d{9}$");
    }

    /**
     * 身份证格式校验
     *
     * @param identityCard 校验数据
     * @return 返回true格式正确 ，返回false格式错误
     */
    public static boolean isValidIdentityCard(String identityCard) {
        return isValidPattern(identityCard, "^[1-9]\\d{5}(18|19|([23]\\d))\\d{2}((0[1-9])|(10|11|12))(([0-2][1-9])|10|20|30|31)\\d{3}[0-9Xx]$");
    }

    /**
     * 银行卡格式校验
     *
     * @param bankCardNumber 校验数据
     * @return 返回true格式正确 ，返回false格式错误
     */
    public static boolean isValidBankCardNumber(String bankCardNumber) {
        return isValidPattern(bankCardNumber, "^(?:62|88|9[1-9])[0-9]{12,27}$");
    }

    /**
     * 密码格式校验
     *
     * @param password 校验数据
     * @return 返回true格式正确 ，返回false格式错误
     */
    public static boolean isValidPassword(String password) {
        return isValidPattern(password, "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{6,20}$");
    }

    /**
     * 校验long类型数据: 长度为1到19位的数字，支持负值
     *
     * @param value 校验数据
     * @return 返回true格式正确 ，返回false格式错误
     */
    public static boolean isValidLong(Long value) {
        return isValidPattern(value.toString(), "^-?\\d{1,19}$");
    }

    /**
     * 校验int类型数据:长度为1到10位的数字，支持负值
     *
     * @param value 校验数据
     * @return 返回true格式正确 ，返回false格式错误
     */
    public static boolean isValidInt(Integer value) {
        return isValidPattern(value.toString(), "^-?\\d{1,10}$");
    }

    /**
     * 账号格式校验：4到16位(字母，数字，下划线，减号)
     *
     * @param value 校验数据
     * @return 返回true格式正确 ，返回false格式错误
     */
    public static boolean isValidAccount(String value) {
        return isValidPattern(value, "^[a-zA-Z0-9_-]{4,16}$");
    }

    /**
     * 邮箱校验：
     * <p>
          ^ 表示匹配字符串的开头。
          [A-Za-z0-9+_.-]+ 表示匹配至少一个或多个大小写字母、数字、加号(+), 下划线(_), 点(.) 或连字符(-)。
          @ 表示匹配电子邮件地址中的 "at" 符号。
          [A-Za-z0-9.-]+ 表示匹配至少一个或多个大小写字母、数字、点(.) 或连字符(-)。
          $ 表示匹配字符串的结尾。
     *</p>
     * @param value 校验数据
     * @return 返回true格式正确 ，返回false格式错误
     *
     */
    public static boolean isValidEmail(String value) {
        return isValidPattern(value, "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    }
}
