public class Test17 {
    public static void main(String[] args) {
        /**
         * 给你一个字符串 s，由若干单词组成，单词前后用一些空格字符隔开。返回字符串中 最后一个 单词的长度。
         * 单词 是指仅由字母组成、不包含任何空格字符的最大子字符串。
         */
        //倒着遍历,遇到第一个空格退出遍历，遍历次数就是最后一个单词的长度
        String str = "Hello World   ";
        char[] ch = str.toCharArray();
        int num = 0;
//        for (int i = ch.length - 1; i > 0; i--) {
//            char c = ch[i];
//            if (c != ' ') {
//                num++;
//            } else {
//                break;
//            }
//        }
//        System.out.println(strLength(str));
        System.out.println(str.length());
        System.out.println(str.trim().length());
    }

    public static int strLength(String str) {
        char[] ch = str.toCharArray();
        int num = 0;
        if (ch[ch.length - 1] == ' ') {
            for (int i = ch.length - 2; i > 0; i--) {
                char c = ch[i];
                if (c != ' ') {
                    num++;
                } else {
                    break;
                }
            }
        }
        for (int i = ch.length - 2; i > 0; i--) {
            char c = ch[i];
            if (c != ' ') {
                num++;
            } else {
                break;
            }
        }
        return num;
    }
}
