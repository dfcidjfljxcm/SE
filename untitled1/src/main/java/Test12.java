import java.util.Scanner;

public class Test12 {
    public static void main(String[] args) {
        //金额转换
        //输入金额
        Scanner sc = new Scanner(System.in);
        int num;
        //判断输入的金额是否有效
        while (true) {
            System.out.println("请输入转换金额");
            num = sc.nextInt();
            if (num >= 0 && num <= 9999999) {
                break;
            } else {
                System.out.println("输入的金额无效，请重新输入");
            }
        }
        //定义一个字符数组
        String[] arr = {"零", "壹", "贰", "叄", "肆", "伍", "陆", "柒", "捌", "玖"};
        String numStr = "";
        while (true) {
            int ge = num % 10;
            num = num / 10;
            numStr = arr[ge] + numStr;
            if (num == 0) {
                break;
            }
        }
        //大写数字不足七位时在前面加零
        int count = 7 - numStr.length();
        for (int i = 0; i < count; i++) {
            numStr = "零" + numStr;
        }
        //3.在前面补0，补齐7位
//        int count = 7 - numStr.length();
//        for (int i = 0; i < count; i++) {
//            numStr = "零" + numStr;
//        }
        //4.插入单位
        //定义一个数组表示单位
        //创建一个字符串用来存最终的结果

        //插入单位
        String moneyStr = "";
        String[] unitArr = {"佰", "拾", "万", "仟", "佰", "拾", "元"};
        for (int i = 0; i < numStr.length(); i++) {
            moneyStr = moneyStr + numStr.charAt(i) + unitArr[i];
        }
        System.out.println(moneyStr);
    }
}
