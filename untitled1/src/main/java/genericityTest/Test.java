package genericityTest;

import java.util.ArrayList;

public class Test {
    public static void main(String[] args) {
        /**
         * 泛型
         * 属性：姓名 年龄
         * 行为：吃东西
         *  波斯猫方法体：一只叫做xxx的，x岁的波斯猫，正在吃小饼干
         *  狸花猫方法体：一只叫做xxx的，x岁的狸花猫，正在吃鱼
         *  泰迪方法体：一只叫做xxx的，x岁的泰迪，正在吃骨头，边吃边蹭
         *  哈士奇方法体：一只叫做xxx的，x岁的哈士奇，正在吃骨头，边吃边拆家
         *
         *  测试类中定义一个方法用于饲养动物
         *   public static void keepPet(ArrayList< ???> list) {
         //遍历集合，调用动物的eat方法
         *   }
         * 要求1：该方法能养所有的猫，但是不能养狗
         * 要求2：该方法能养所有的狗，但是不能养猫
         * 要求3：该方法能养所有的动物，但是不能传递其他类型
         */
        ChineseLiHua lh=new ChineseLiHua("蓝波",3);
        Persian persian= new Persian("肥波",2);

        ArrayList list=new ArrayList();
        list.add(persian);
        list.add(lh);

        keepPet(list);

    }
    public static void keepPet(ArrayList<? extends Cat> list) {
        for (int i = 0; i < list.size(); i++) {
            list.get(i).eat();
        }
    }
}
