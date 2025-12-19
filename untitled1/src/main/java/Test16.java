public class Test16 {
    public static void main(String[] args) {
        /**
         * 给定两个字符串，A和B。
         * A的旋转操作就是将A最左边的字符串移动到最右边。
         * 例如 若A="abcde",移动一次之后结果就是"bcdea"
         * 如果在若干次调整操作之后，A能变成B,那么返回True
         * 不能匹配就返回false
         */
        String strA = "abcdeg";
        String strB = "cdegab";
//       boolean bool= check(strA, strB);
        System.out.println(check(strA, strB));
    }

    public static boolean check(String strA, String strB) {
        if (strA.length() != strB.length()) {
            return false;
        }
        for (int i = 0; i < strA.length(); i++) {
            strA = rotate2(strA);
            if (strA.equals(strB)) {
                return true;
            }
        }

        return false;
    }

    //如果我们看到要修改字符串的内容
    //有两种方法：
    //1.使用subString进行截取，把左边的字符串截取出来拼接到右边
    //2.可以把字符串先变成一个字符串数组，
    // 然后调整字符串数组里面的数据，然后再把字符串数组变成字符串
    public static String rotate(String str) {
        //截取左侧第一个字符串
        char ch = str.charAt(0);
        //把截取到的字符拼接到右侧
        String endStr = str.substring(1);
        return endStr + ch;
    }

    public static String rotate2(String str) {
        char[] ch = new char[str.length()];
        for (int i = 0; i < str.length(); i++) {
            ch[i] = str.charAt(i);
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i < str.length(); i++) {
            sb.append(ch[i]);
        }
        return sb.append(ch[0]).toString();
//        sb.append(ch, ch[1], ch[0]).toString();
    }
}
