package JUCDome.workbookDome.Dome13;

import java.math.BigDecimal;
import java.util.Random;

public class MyThread extends Thread {
    //    static double money = 100;
    static BigDecimal money = new BigDecimal("100.00");
    //    final double MIN = 0.01;
    final static BigDecimal MIN = new BigDecimal("0.01");
    static int count = 3;

    @Override
    public void run() {
        synchronized (JUCDome.workbookDome.Dome14.MyThread.class) {
            if (count == 0) {
                //判断 红包已经被抢完了 到末尾了
                System.out.println(getName() + "没抢到红包");
            } else {
                //红包还没有被抢完
                //定义一个变量，表示中奖的金额
//                double price;
                BigDecimal price;
                if (count == 1) {
                    //此时就还剩下一个红包 无需再随机 剩余的钱都是他的
                    price = money;
                } else {
                    //表示第一次 第二次随机
                    Random random = new Random();
                    //随机的范围
//                    double bounds = money - (count - 1) * MIN;
                    double bounds = money.subtract(BigDecimal.valueOf(count - 1).multiply(MIN)).doubleValue();
                    price = BigDecimal.valueOf(random.nextDouble(bounds));
                    if (price.doubleValue() < MIN.doubleValue()) {
                        price = MIN;
                    }
                }

                //设置抽中红包，小数点保留两位，四舍五入
                price = price.setScale(2, BigDecimal.ROUND_HALF_UP);

                //从money中扣除当前中奖的金额
                money = money.subtract(price);
                count--;
                //打印红包信息
                System.out.println(getName() + "抢到了" + price + "元");
            }
        }
    }
}