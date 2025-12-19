import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Test23 {
    public static void main(String[] args) throws ParseException {
//        //2000-11-11 ————>2000年11月11日
//        String str = "2000-11-11";
//        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
//        Date date = sdf.parse(str);
//        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy年MM月dd日");
//        str = simpleDateFormat.format(date);
//        System.out.println(str);

        //秒杀活动
        // 时间 2023年11月11日 11:00:00 开始
        //     2023年11月11日 11:10:00 结束
        //下单时间 2023年11月11日 11:01:00  2023年11月11日 11:11:00

        String startTime = "2023年11月11日 11:00:00";
        String endTime = "2023年11月11日 11:10:00";
        String orderTime = "2023年11月11日 11:11:00";

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
        Date startDateTime = sdf.parse(startTime);
        Date endDateTime = sdf.parse(endTime);
        Date orderDateTime = sdf.parse(orderTime);
        sdf.format(startDateTime);
        if (orderDateTime.getTime() >= startDateTime.getTime() &&
                orderDateTime.getTime() <= endDateTime.getTime()) {
            System.out.println("秒杀下单成功");
        } else {
            System.out.println("秒杀下单失败");
        }
    }
}