package moe.nova.util;

import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class StringUtil {

    /**
     * 10位数字 + 3位大写字母或数字 + 6位或9位数字
     */
    private static final Pattern CODE_PATTERN = Pattern.compile("\\d{10}[A-Z0-9]{3}(\\d{6}|\\d{9})");

    public static String removeWhitespaces(final String input) {
        return Arrays.stream(input.split("\n")).map(String::trim).collect(Collectors.joining(" "));
    }

    public static int[] getCodePoints(final String input) {
        if (input == null || input.isEmpty()) return new int[0];
        int length = input.length();
        int[] res = new int[length];
        for (int offset = 0, i = 0; offset < length; ) {
            int ch = input.codePointAt(offset);
            res[i++] = ch;
            offset += Character.charCount(ch);
        }
        return res;
    }

    public static boolean isNullOrBlank(final String input) {
        return input == null || input.isBlank();
    }

    public static boolean isNotBlank(final String input) {
        return !isNullOrBlank(input);
    }

    public static boolean isNullOrEmpty(final String input) {
        return input == null || input.isEmpty();
    }

    public static boolean isNotEmpty(final String input) {
        return !isNullOrEmpty(input);
    }

    /**
     * 判断字符串是否符合规则：10位数字 + 3位大写字母或数字 + 6位或9位数字。
     * 例如：{@code 1234567890ABC123456}（19位）或 {@code 1234567890AB123456789}（22位）。
     */
    public static boolean isValidCode(final String input) {
        return input != null && CODE_PATTERN.matcher(input).matches();
    }

    static void main() {
        String hybrid = "我能吞下glass而不伤害body";
        int[] codePoints = StringUtils.toCodePoints(hybrid);
        for (int codePoint : codePoints) {
            IO.println(Character.toString(codePoint));
        }

        IO.println(isValidCode("1234567890ABC123456"));     // true
        IO.println(isValidCode("1234567890A1B123456789"));  // true
        IO.println(isValidCode("1234567890abc123456"));     // false，含小写字母
        IO.println(isValidCode("1234567890AB1234567"));     // false，中间不足3位
        IO.println(isValidCode("1234567890ABC12345"));      // false，末尾5位
        IO.println(isValidCode(null));                      // false
    }
}
