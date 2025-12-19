package exceptionDome;

import java.util.Scanner;

public class Test2 {
    public static void main(String[] args) {
        /**
         * 需求：
         * 键盘录入学生的姓名和年龄
         * 姓名的长度在3~10之间
         * 年龄的范围18-40
         * 超出这个范围是异常数据不能赋值，
         * 需要重新录入一次，一直录到正确为止
         *
         * 需要考虑用户在键盘录入时的所有情况
         * 比如：录入年龄超出范围，录入年龄时出现abc等情况
         */
        Scanner sc = new Scanner(System.in);
        Student student = new Student();
        while (true) {
            try {
                System.out.print("姓名：");
                String name = sc.nextLine();
                System.out.print("年龄：");
                int age = Integer.parseInt(sc.nextLine());
                student.setName(name);
                student.setAge(age);
                break;
            } catch (NumberFormatException e) {
                System.out.println("年龄的格式有误，请输入数字");
            } catch (RuntimeException e) {
                System.out.println("姓名的长度或者年龄范围有误");
            }
        }
        System.out.println(student);
    }
}