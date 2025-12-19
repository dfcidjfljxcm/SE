public class Test2 {
    public static void main(String[] args) {
//        //一开始车上没有乘客
//        int count=0;
//        //第一站上来了一个，没有乘客下车
//        count=count+1;
//        //第二站上来了2个，下车一个
//        count=count+2-1;
//        //第三站上来2个，下车一个
//        count=count+2-1;
//        //第四站下来一个
//        count=count-1;
//        //第五站上来一个
//        count=count+1;
//        //请问到终点站时车上一共有几个
//        System.out.println("车辆到达终点站时一个有"+count+"个人");
        //打印九九乘法表
        for (int i=1;i<=9;i++){
            for (int j=1;j<=i;j++){
                System.out.print(i+"*"+j+"="+i*j+'\t');
            }
            System.out.println();
        }
    }
}
