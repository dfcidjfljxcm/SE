package exceptionDome;

public class Test1 {
    public static void main(String[] args) {
        /**
         * 捕获异常
         */
        try {
            int a=2/0;
        }catch (RuntimeException e){
            System.out.println("运行产生了异常"+e);
        }
        finally {
            System.out.println("f");
        }
    }
}