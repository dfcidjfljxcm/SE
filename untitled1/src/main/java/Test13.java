public class Test13 {
    public static void main(String[] args) {
        //手机信号屏蔽15478954578——>154****4578
        String str = "15478954578";
        String beginStr = str.substring(0, 3);
        String endStr = str.substring(7);
        String newStr = beginStr + "****" + endStr;
        System.out.println(newStr);
    }
}