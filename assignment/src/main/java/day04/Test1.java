package day04;

public class Test1 {
    public static void main(String[] args) {
        /**
         * 李雷想买一个价值7988元的新手机，
         * 她的旧手机在二手市场能卖1500元，
         * 而手机专卖店推出以旧换新的优惠，
         * 把她的旧手机交给店家，新手机就能够打8折优惠。
         * 为了更省钱，李雷要不要以旧换新？请在控制台输出。
         */
        //phone
        int oldPhoneMoney = 1500;
        int newPhoneMoney = 7988;
        //计算以旧换新打折和旧手机回收两种情况
//        //以旧换新 打折后支付的钱
//        double discountMoneyMoney = newPhoneMoney * 0.8;
//        //二手手机回收后再买新手机所需要支付的钱
//        double money = newPhoneMoney - oldPhoneMoney;
        if (newPhoneMoney * 0.8 < (newPhoneMoney - oldPhoneMoney)) {
            System.out.println("以旧换新更省钱");
        }
        System.out.println("以旧换新 打折后支付的钱" + newPhoneMoney * 0.8);
        System.out.println("二手手机回收后再买新手机所需要支付的钱" + (newPhoneMoney - oldPhoneMoney));
    }
}
