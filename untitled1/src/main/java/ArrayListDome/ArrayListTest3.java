package ArrayListDome;

import java.util.ArrayList;

public class ArrayListTest3 {
    public static void main(String[] args) {
        /**
         * 需求：定义一个javabean类：Phone
         * Phone属性：品牌，价格
         * main方法中定义一个集合，存入三个手机对象
         * 分别为：小米 1000 苹果 8000 锤子 2999
         * 定义一个方法，将价格低于3000的手机信息返回
         */
        ArrayList<Phone> list = new ArrayList<>();
        Phone phone1 = new Phone("小米", 1000);
        Phone phone2 = new Phone("苹果", 8000);
        Phone phone3 = new Phone("锤子", 2999);
        list.add(phone1);
        list.add(phone2);
        list.add(phone3);
        forList(getInfo(list));
    }

    public static ArrayList<Phone> getInfo(ArrayList<Phone> list) {
        ArrayList<Phone> temp = new ArrayList<>();
        //将价格低于3000的手机信息返回
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getPrice() < 3000) {
                temp.add(list.get(i));
            }
        }
        return temp;
    }

    //打印集合元素
    public static void forList(ArrayList<Phone> list) {
        for (int i = 0; i < list.size(); i++) {
            System.out.println("品牌：" + list.get(i).getBrand());
            System.out.println("价格：" + list.get(i).getPrice());
            System.out.println();
        }
    }
}
