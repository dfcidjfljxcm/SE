import java.util.Scanner;

public class Test5 {
    public static void main(String[] args) {
//        //身高是具有遗传性的，子女的身高和父母的身高有一定的关系。假定，父母和子女的身高遗传关系如下：
//        //儿子身高（厘米）＝(父亲身高＋母亲身高) ×1.08÷2
//        //女儿身高（厘米）＝(父亲身高×0.923＋母亲身高) ÷2
//        //现有父亲身高177CM,母亲身高165CM。求子女身高分别预计为多少？
//        //father
//        //mother
//        double fatherLength = 177;
//        double motherLength = 165;
//        double boyLength = (fatherLength + motherLength) * 1.08 / 2;
//        double girlLength = (fatherLength * 0.923 + motherLength) / 2;
//        System.out.println("预测男孩身高为" + boyLength + "cm");//184.68cm
//        System.out.println("预测女孩身高为" + girlLength + "cm");//164.1855cm

//        //红茶妹妹有21元钱，她攒了几天钱之后自己的钱比原来的两倍还多三块。绿茶妹妹有24元钱，她攒了几天钱之后自己的钱正好是原来的两倍。那么红茶和绿茶现在的钱一样多，请问对么？
//        //black tea  green tea money
//        //刚开始钱
//        int blackMoney=21;
//        int greenMoney=24;
//        //几天后
//        blackMoney=blackMoney*2+3;
//        greenMoney=greenMoney*2;
//        System.out.println(greenMoney==blackMoney); //false


//        //某小伙想定一份外卖，商家的优惠方式如下：
//        // 鱼香肉丝单点24元，油炸花生米单点8元，米饭单点3元。
//        // 订单满30元8折优惠。鱼香肉丝优惠价16元，但是优惠价和折扣不能同时使用。
//        // 那么这个小伙要点这三样东西，最少要花多少钱？
//
//        //meat peanut rice price
//        int meatPrice = 24;
//        int peanutsPrice = 8;
//        int ricePrice = 3;
//        double price = meatPrice + peanutsPrice + ricePrice;
//        double price1, price2;
//        if (price > 30) {
//            price1 = price * 0.8;
//            price2 = 16 + peanutsPrice + ricePrice;
//            price = price1 > price2 ? price2 : price1;
//            System.out.println(price1);
//            System.out.println(price2);
//        } else {
//            System.out.println("总价小于30，不能优惠或者打折");
//        }
//
//        System.out.println("最少要花" + price + "y");// 27


//        //数字6是一个真正伟大的数字，键盘录入两个整数。
//        //如果其中一个为6，最终结果输出true。
//        //如果它们的和为6的倍数。最终结果输出true。
//        //其他情况都是false。
//        Scanner sc = new Scanner(System.in);
//        System.out.println("请输入两位整数");
//        int sum = sc.nextInt();
//        int shi = sum / 10;
//        int ge = sum % 10;
//        if (shi == 6 || ge == 6 || shi + ge == 6) {
//            System.out.println(true);
//        } else {
//            System.out.println(false);
//        }

        //键盘录入一个三位数，求这个三位数每一位的数字和。
        //举例：
        //键盘录入123。那么每一位数字相加为：1 + 2 + 3，和为：7。
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("请输入三位数");
//        int sc = scanner.nextInt();
//        int ge = sc % 10;
//        int shi = sc % 100 / 10;
//        int bai = sc / 100;
//        int sum = ge + shi + bai;
//        System.out.println("三位数每一位的数字和 " + sum);// 123 7
        int a = 128;
        byte b = (byte) a;
        System.out.println(b);


    }
}
