import java.util.Scanner;

public class Test15 {
    public static void main(String[] args) {
        /**
         * 键盘录入一个字符串
         * 要求1：长度为小于等于9
         * 要求2：只能是数字
         *       将内容变成罗马数字
         *  以下是阿拉伯数字跟罗马数字的对比关系：
         *  I-1,II-2,III-3,IV-4,V-5,VI-6,VIII-8,IX-9
         *  注意：
         *  罗马数字里面没有0的
         *  如果键盘录入的数字包含0，可以变成"" （长度为0的字符串）
         */
        //键盘录入一个字符串
        Scanner sc = new Scanner(System.in);
        String str;
        while (true) {
            str = sc.next();
            boolean flag = checkStr(str);
            if (flag) {
                break;
            } else {
                System.out.println("输入不符合要求");
                continue;
            }
        }
        StringBuilder strB = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            int num = ch - '0';
            String strL = changeLuoMa(num);
            strB.append(strL);
        }
        System.out.println(strB);
    }

    public static String changeLuoMa(int number) {
        String[] ch = {"", "I", "II", "III", "IV", "V", "VI", "VIII", "IX" };
        return ch[number];
    }

    public static boolean checkStr(String str) {
        // 要求1：长度为小于等于9
        if (str.length() > 9) {
            return false;
        }
        // 要求2：只能是数字
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch < '0' || ch > '9') {
                return false;
            }
        }
        return true;
    }
}