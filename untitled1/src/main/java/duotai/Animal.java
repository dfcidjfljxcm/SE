package duotai;

public class Animal {

    private int age;
    private String color;

    //eat(String something)(something表示吃的东西)

    public Animal() {
    }

    public Animal(int age, String color) {
        this.age = age;
        this.color = color;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    //eat(String something)(something表示吃的东西)
    public void eat(String something) {

    }
}
