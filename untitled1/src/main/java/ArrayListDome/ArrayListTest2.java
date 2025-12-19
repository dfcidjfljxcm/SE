package ArrayListDome;

import java.util.ArrayList;

public class ArrayListTest2 {
    public static void main(String[] args) {
        /**
         * 需求：
         * 1.main 方法中定义一个集合，存入三个用户对象。
         * 用户属性为：id username password
         * 2.要求：定义一个方法，根据id查找对应的用户信息
         * 如果存在，返回true
         * 如果不存在，返回false
         */
        ArrayList<User> userArrayList = new ArrayList<>();
        User user1 = new User("1", "张三", "1544");
        User user2 = new User("2", "李四", "8541");
        User user3 = new User("3", "王五", "8874");
        userArrayList.add(user1);
        userArrayList.add(user2);
        userArrayList.add(user3);

        System.out.println(getById("8", userArrayList));
    }

    public static boolean getById(String id, ArrayList<User> userList) {
        for (int i = 0; i < userList.size(); i++) {
            if (userList.get(i).getId().equals(id)) {
                return true;
            }
        }

        return false;
    }
}
