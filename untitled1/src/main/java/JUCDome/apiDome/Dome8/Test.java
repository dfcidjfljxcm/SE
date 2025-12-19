package JUCDome.apiDome.Dome8;

public class Test {
    public static void main(String[] args) {

        Cook cook = new Cook();
        cook.setName("厨师");
        cook.start();

        Foodie foodie = new Foodie();
        cook.setName("吃货");
        foodie.start();
    }
}