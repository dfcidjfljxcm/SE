package genericityTest;

public class ChineseLiHua extends Cat{
    public ChineseLiHua(String name, int age) {
        super(name, age);
    }

    public ChineseLiHua() {
    }

    public void eat() {
        System.out.println("一只叫做"+this.getName()+"的，"+this.getAge()+"岁的狸花猫，正在吃鱼");
    }
}
