package IODome.practiceDome;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test1 {
    public static void main(String[] args) throws IOException {
         /*
         制造假数据：
             获取姓氏：https://hanyu.baidu.com/shici/detail?pid=0b2f26d4c0ddb3ee693fdb1137ee1b0d&from=kg0
             获取男生名字：http://www.haoming8.cn/baobao/10881.html
             获取女生名字：http://www.haoming8.cn/baobao/7641.html
        */

        //1.定义变量记录网址
        String familyNameNet = "https://hanyu.baidu.com/shici/detail?pid=0b2f26d4c0ddb3ee693fdb1137ee1b0d&from=kg0";
        String boyNameNet = "http://www.haoming8.cn/baobao/10881.html";
        String girlNameNet = "http://www.haoming8.cn/baobao/7641.html";

        //2.爬取数据,把网址上所有的数据拼接成一个字符串
        String familyNameStr = webCrawler(familyNameNet);
//        System.out.println(familyNameStr);
        String boyNameStr = webCrawler(boyNameNet);
        String girlNameStr = webCrawler(girlNameNet);

        ArrayList<String> familyTempData = getData(familyNameStr, "([\\u4E00-\\u9FA5]{4})(，|。)", 1);
        ArrayList<String> boyTempData = getData(boyNameStr, "([\\u4E00-\\u9FA5]{2})(、|。)", 1);
        ArrayList<String> girlTempData = getData(girlNameStr, "(.. ){4}..", 0);


//        System.out.println(familyTempData);
//        System.out.println(boyTempData);
//        System.out.println(girlTempData);

        //处理数据，把姓氏赵钱孙李分割成 赵,钱,孙,李
        //遍历数组 拿到赵钱孙李 遍历字符串分割成 赵,钱,孙,李
        ArrayList<String> familyList = new ArrayList<>();
        for (String str : familyTempData) {
            for (int i = 0; i < str.length(); i++) {
                familyList.add(str.charAt(i) + "");
            }
        }

        //处理男生名字里重复的数据
        ArrayList<String> boyList = new ArrayList<>();
        for (String str : boyTempData) {
            if (!boyList.contains(str)) {
                boyList.add(str);
            }
        }

        //处理女生的名字
        //彤舞 芊静 艾丝 惠蕙 语月 以" "为分割标准

//        String str = "彤舞 芊静 艾丝 惠蕙 语月";
//        String[] split = str.split(" ");
//        System.out.println(Arrays.toString(split));

        ArrayList<String> girlList = new ArrayList<>();
        for (String str : girlTempData) {
            String[] split = str.split(" ");
            girlList.addAll(Arrays.asList(split));
        }

        ArrayList<String> infos = getInfos(familyList, boyList, girlList, 100, 150);
        System.out.println(infos.size());

        //将得到的姓名存放到硬盘里面
        BufferedWriter bw = new BufferedWriter(new FileWriter("E:\\FileTest\\name.txt"));
//        bf.write(infos.stream().collect(Collectors.joining("\n")));
        for (String info : infos) {
            bw.write(info);
            bw.newLine();
        }
        bw.close();
    }

    /**
     * 张三-男-23  姓名-性别-年龄
     *
     * @param familyList 姓氏集合
     * @param boyList    男生姓名
     * @param girlList   女生姓名
     * @param boyCount   生成男生名字的数量
     * @param girlCount  生成女生名字的数量
     * @return 返回生成姓名集合
     */
    public static ArrayList<String> getInfos(ArrayList<String> familyList, ArrayList<String> boyList, ArrayList<String> girlList,
                                             int boyCount, int girlCount) {

        //生成男生的姓名
        HashSet<String> Set = new HashSet<>();
        while (true) {
            if (Set.size() == boyCount) {
                break;
            }
            Collections.shuffle(familyList);
            Collections.shuffle(boyList);
            Set.add(familyList.get(0) + boyList.get(0) + "-男");
        }

        //生成女生的姓名
        while (true) {
            if ((Set.size() - boyCount) == girlCount) {
                break;
            }
            Collections.shuffle(familyList);
            Collections.shuffle(girlList);
            Set.add(familyList.get(0) + boyList.get(0) + "-女");
        }

        //添加年龄
        ArrayList<String> list = new ArrayList<>();
        Random ran = new Random();
        for (String str : Set) {
            int nextInt = ran.nextInt(10) + 16;
            list.add(str + "-" + nextInt);
        }
        return list;
    }

    public static ArrayList<String> getRanAge(HashSet<String> set) {
        ArrayList<String> list = new ArrayList<>();
        Random ran = new Random();

        for (String str : set) {
            int nextInt = ran.nextInt(16, 26);
            list.add(str + "-" + nextInt);
        }
        return list;
    }

    /*
     * 作用：根据正则表达式获取字符串中的数据
     * 参数一：
     *       完整的字符串
     * 参数二：
     *       正则表达式
     * 参数三：
     *      获取数据
     *       0：获取符合正则表达式所有的内容
     *       1：获取正则表达式中第一组数据
     *       2：获取正则表达式中第二组数据
     *       ...以此类推
     * 返回值：
     *       真正想要的数据
     * */
    private static ArrayList<String> getData(String str, String regex, int index) {
        //1.创建集合存放数据
        ArrayList<String> list = new ArrayList<>();
        //2.按照正则表达式的规则，去获取数据
        Pattern pattern = Pattern.compile(regex);
        //按照pattern的规则，到str当中获取数据
        Matcher matcher = pattern.matcher(str);
        while (matcher.find()) {
            list.add(matcher.group(index));
        }
        return list;
    }

    public static String webCrawler(String net) throws IOException {
        //定义StringBuilder拼接爬取到的数据
        StringBuilder sb = new StringBuilder();

        //创建一个URL对象
        URL url = new URL(net);
        //连接上这个网址
        URLConnection con = url.openConnection();
        //读取数据
        InputStreamReader isr = new InputStreamReader(con.getInputStream());
        int ch;
        while ((ch = isr.read()) != -1) {
            sb.append((char) ch);
        }
        isr.close();
        return sb.toString();
    }
}
