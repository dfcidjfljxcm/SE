package duotai;

public class Cat extends Animal {

    public Cat() {
    }

    public Cat(int age, String color) {
        super(age, color);
    }

    //逮老鼠catchMouse方法(无参数)
    public void catchMouse() {
        System.out.println("cat catch mouse");
    }

    @Override
    public void eat(String something) {
        //3岁的灰颜色的猫眯着眼睛侧着头吃鱼
        System.out.println(getAge() + "岁的" + getColor() + "颜色的猫两只前腿死死的抱住" + something + "猛吃");
    }
}
