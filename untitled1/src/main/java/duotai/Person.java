package duotai;

public class Person {
    /**
     * 定义Person类//饲养员
     * 属性：
     * 姓名，年龄
     * 行为：
     * keepPet(Dog dog,String something)方法
     * 功能：喂养宠物狗，something表示喂养的东西
     * 行为：
     * keepPet(Cat cat,String something)方法
     * 功能：喂养宠物猫，something表示喂养的东西
     * 生成空参有参构造，set和get方法
     */
    private String name;
    private int age;

    public Person() {
    }

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    //喂动物的方法
    public void keepPet(Animal animal, String something) {
        //年龄为30岁的老王养了一只黑颜色的2岁的狗
        //2岁的黑颜色的狗两只前腿死死的抱住骨头猛吃
        if(animal instanceof Dog d){
            System.out.println("年龄为" + age + "岁的" + name + "养了一只" + animal.getColor() + "颜色的" + animal.getAge() + "岁的狗");
            d.eat(something);
        }else if(animal instanceof Cat c){
            System.out.println("年龄为" + age + "岁的" + name + "养了一只" + c.getColor() + "颜色的" + c.getAge() + "岁的猫");
            c.eat(something);
        }else{
            System.out.println("没有这种动物");
        }
//        System.out.println("年龄为" + getAge() + "岁的" + getName() + "养了一只" + animal.getColor() + "颜色的" + animal.getAge() + "岁的");
//        animal.eat(something);
    }

}
