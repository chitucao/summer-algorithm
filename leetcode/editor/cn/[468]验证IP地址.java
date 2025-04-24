//给定一个字符串 queryIP。如果是有效的 IPv4 地址，返回 "IPv4" ；如果是有效的 IPv6 地址，返回 "IPv6" ；如果不是上述类型的
//IP 地址，返回 "Neither" 。
//
// 有效的IPv4地址 是 “x1.x2.x3.x4” 形式的IP地址。 其中 0 <= xi <= 255 且 xi 不能包含 前导零。例如: “192.1
//68.1.1” 、 “192.168.1.0” 为有效IPv4地址， “192.168.01.1” 为无效IPv4地址; “192.168.1.00” 、 “1
//92.168@1.1” 为无效IPv4地址。
//
// 一个有效的IPv6地址 是一个格式为“x1:x2:x3:x4:x5:x6:x7:x8” 的IP地址，其中:
//
//
// 1 <= xi.length <= 4
// xi 是一个 十六进制字符串 ，可以包含数字、小写英文字母( 'a' 到 'f' )和大写英文字母( 'A' 到 'F' )。
// 在 xi 中允许前导零。
//
//
// 例如 "2001:0db8:85a3:0000:0000:8a2e:0370:7334" 和 "2001:db8:85a3:0:0:8A2E:0370:7
//334" 是有效的 IPv6 地址，而 "2001:0db8:85a3::8A2E:037j:7334" 和 "02001:0db8:85a3:0000:000
//0:8a2e:0370:7334" 是无效的 IPv6 地址。
//
//
//
// 示例 1：
//
//
//输入：queryIP = "172.16.254.1"
//输出："IPv4"
//解释：有效的 IPv4 地址，返回 "IPv4"
//
//
// 示例 2：
//
//
//输入：queryIP = "2001:0db8:85a3:0:0:8A2E:0370:7334"
//输出："IPv6"
//解释：有效的 IPv6 地址，返回 "IPv6"
//
//
// 示例 3：
//
//
//输入：queryIP = "256.256.256.256"
//输出："Neither"
//解释：既不是 IPv4 地址，又不是 IPv6 地址
//
//
//
//
// 提示：
//
//
// queryIP 仅由英文字母，数字，字符 '.' 和 ':' 组成。
//
// Related Topics 字符串 👍 135 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.regex.Pattern;

/**
 * 解法1：使用内置函数
 * 解法2：正则表达式
 * 解法3：分治法  PF
 * <p>
 * Tip
 * try中的代码块不会被编译器优化，最好不要在面试中使用
 */
class Solution {
    public String validIPAddress(String queryIP) {
        return solution0(queryIP);
    }

    /**
     * Java标准库
     * #思路
     * 注意这里不能解决IPv4前导零的情况（IPv6允许前导零），内置函数在前导零时不会报错
     */
    public String solution1(String queryIP) {
        try {
            return InetAddress.getByName(queryIP) instanceof Inet4Address ? "IPv4" : "IPv6";
        } catch (Exception e) {
            return "Neither";
        }
    }

    /**
     * 正则表达式
     * #思路
     * 性能不太好
     */
    public String solution2(String queryIP) {
        String chunkIPv4 = "([0-9]|[1-9][0-9]|1[0-9][0-9]|2[0-4][0-9]|25[0-5])";
        Pattern patternIPv4 = Pattern.compile("^(" + chunkIPv4 + "\\.){3}" + chunkIPv4 + "$");

        String chunkIPv6 = "([0-9a-fA-F]{1,4})";
        Pattern patternIPv6 = Pattern.compile("^(" + chunkIPv6 + "\\:){7}" + chunkIPv6 + "$");

        if (queryIP.contains(".")) {
            return (patternIPv4.matcher(queryIP).matches()) ? "IPv4" : "Neither";
        } else if (queryIP.contains(":")) {
            return (patternIPv6.matcher(queryIP).matches()) ? "IPv6" : "Neither";
        }
        return "Neither";
    }

    /**
     * 分治
     * #思路
     * 先拆分成多块，然后每块应用相同的校验逻辑；
     * 其实就是遍历；
     */
    public String solution3(String queryIP) {
        if (queryIP.chars().filter(ch -> ch == '.').count() == 3) {
            return validateIPv4(queryIP);
        } else if (queryIP.chars().filter(ch -> ch == ':').count() == 7) {
            return validateIPv6(queryIP);
        }
        return "Neither";
    }

    // split(regex,limit)  -1：不会丢弃后面的空串
    // https://blog.51cto.com/nxlhero/3764734
    private String validateIPv4(String ip) {
        String[] nums = ip.split("\\.", -1);    // 这里分割注意转义
        for (String num : nums) {
            // 长度不对
            if (num.length() == 0 || num.length() > 3) {
                return "Neither";
            }
            // 前导零
            if (num.charAt(0) == '0' && num.length() != 1) {
                return "Neither";
            }
            // 是否都是数字
            for (char ch : num.toCharArray()) {
                if (!Character.isDigit(ch)) {
                    return "Neither";
                }
            }
            // 判断数字大小 <255
            if (Integer.parseInt(num) > 255) {
                return "Neither";
            }
        }
        return "IPv4";
    }

    private String validateIPv6(String ip) {
        String[] nums = ip.split("\\:", -1);
        String hexdigits = "0123456789abcdefABCDEF";
        for (String num : nums) {
            // 长度不对
            if (num.length() == 0 || num.length() > 4) {
                return "Neither";
            }
            // 不是有效的IPv6字符串
            for (char ch : num.toCharArray()) {
                if (hexdigits.indexOf(ch) == -1) {
                    return "Neither";
                }
            }
        }
        return "IPv6";
    }

    public String solution0(String queryIP) {
        if (queryIP.chars().filter(e -> e == '.').count() == 3) {
            return validIpv4(queryIP);
        } else if (queryIP.chars().filter(e -> e == ':').count() == 7) {
            return validIPv6(queryIP);
        } else {
            return "Neither";
        }
    }

    private String validIpv4(String queryIP) {
        String[] strs = queryIP.split("\\.", -1);
        for (String str : strs) {
            if (str.length() == 0 || str.length() > 3) {
                return "Neither";
            }
            if (str.charAt(0) == '0' && str.length() != 1) {
                return "Neither";
            }
            for (char ch : str.toCharArray()) {
                if (!Character.isDigit(ch)) {
                    return "Neither";
                }
            }
            if (Integer.valueOf(str) > 255) {
                return "Neither";
            }
        }
        return "IPv4";
    }

    private String validIPv6(String queryIP) {
        String[] strs = queryIP.split("\\:", -1);
        String hexdigts = "0123456789abcdefABCDEF";
        for (String str : strs) {
            if (str.length() == 0 || str.length() > 4) {
                return "Neither";
            }
            for (char ch : str.toCharArray()) {
                if (hexdigts.indexOf(ch) == -1) {
                    return "Neither";
                }
            }
        }
        return "IPv6";
    }
}
//leetcode submit region end(Prohibit modification and deletion)
