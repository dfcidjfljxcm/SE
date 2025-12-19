package day8;

public class Test1 {
    /**
     * 定义手机类，手机有品牌(brand),价格(price)和颜色(color)三个属性，有打电话call()和sendMessage()两个功能。
     *
     * 请定义出手机类，类中要有空参、有参构造方法，set/get方法。
     *
     * 定义测试类，在主方法中使用空参构造创建对象，使用set方法赋值。
     */
    public static void main(String[] args) {
        Phone phone = new Phone("三星 ",15889.0,"红色");
        phone.show();
    }
}
