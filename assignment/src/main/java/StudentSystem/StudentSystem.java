package StudentSystem;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentSystem {
    public static void main(String[] args) {
        /**
         * "1：添加学生"
         * "2：删除学生"
         * "3：修改学生"
         * "4：查询学生"
         * "5：退出"
         * "请输入您的选择:"
         */
        ArrayList<Student> students = new ArrayList<>();
        while (true) {
            System.out.println("--------------欢迎来到学生管理系统-------------------");
            System.out.println("1：添加学生");
            System.out.println("2：删除学生");
            System.out.println("3：修改学生");
            System.out.println("4：查询学生");
            System.out.println("5：退出");
            System.out.println("请输入您的选择:");
            Scanner sc = new Scanner(System.in);
            String choose = sc.nextLine();
            switch (choose) {
                case "1" -> {
                    System.out.println("添加学生信息");
                    addStudent(students);
                }
                case "2" -> {
                    System.out.println("删除学生信息");
                    deleteStudent(students);
                }
                case "3" -> {
                    System.out.println("修改学生信息");
                    revamp(students);
                }
                case "4" -> {
                    System.out.println("查询学生信息");
                    queryStudentInfo(students);
                }
                case "5" -> System.out.println("退出");
                default -> System.out.println("没有这个选项，请重新输入");
            }
        }
    }

    /**
     * 键盘录入要修改的学生id，需要满足以下要求
     * <p>
     * * id存在，继续录入其他信息
     * * id不存在，需要提示不存在，并回到初始菜单
     */
    public static void revamp(ArrayList<Student> students) {
        Scanner sc = new Scanner(System.in);
        System.out.println("学生id");
        String sid = sc.next();
        boolean flag = contains(sid, students);
        if (flag) {
            int i = getById(sid, students);
            System.out.println("学生姓名");
            String sName = sc.next();
            System.out.println("学生年龄");
            int sAge = sc.nextInt();
            System.out.println("学生家庭住址");
            String address = sc.next();

//            Student student = students.get(i);
//            student.setId(sid);
//            student.setName(sName);
//            student.setAge(sAge);
//            student.setAddress(address);
            Student student = new Student(sid, sName, sAge, address);
            students.set(i, student);
            System.out.println("学生信息修改成功");
        } else {
            System.out.println("输入的id不存在");
        }
    }

    //根据id查询学生信息，返回该id在集合中的位置
    public static int getById(String id, ArrayList<Student> students) {
        for (int i = 0; i < students.size(); i++) {
            Student student = students.get(i);
            if (student.getId().equals(id)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * 键盘录入要删除的学生id，需要满足以下要求：
     * * id存在删除
     * * id不存在，需要提示不存在，并回到初始菜单
     */
    public static void deleteStudent(ArrayList<Student> stu) {
        Scanner sc = new Scanner(System.in);
        System.out.println("输入要删除的学生id");
        String sid = sc.next();
        boolean flag = contains(sid, stu);
        if (flag) {
            //删除该id的学生信息
            //根据id查询该学生在集合中的位置，找到位置并删除
            int i = getById(sid, stu);
            stu.remove(i);
        } else {
            System.out.println("id不存在");
        }
        System.out.println("删除成功");
    }

    /**
     * query
     * 打印所有的学生信息，需要满足以下要求
     * 如果没有学生信息，提示：当前无学生信息，请添加后再查询
     * 如果有学生信息，需要按照以下格式输出。（不用过于纠结对齐的问题）
     * id			姓名		年龄		家庭住址
     * heima001	张三		23		 南京
     * heima002	李四		24		 北京
     * heima003	王五		25		 广州
     * heima004	赵六	 	26		 深圳
     *
     * @param stu
     */
    public static void queryStudentInfo(ArrayList<Student> stu) {
        if (stu.size() == 0) {
            System.out.println("当前无学生信息，请添加后再查询");
            return;
        }
        System.out.println("id\t\t\t姓名\t\t年龄\t\t家庭住址");
        for (int i = 0; i < stu.size(); i++) {
            Student student = stu.get(i);
            System.out.println(student.getId() + "\t\t" + student.getName() + "\t"
                    + student.getAge() + "\t" + student.getAddress());
        }
    }

    //键盘录入每一个学生信息并添加，需要满足以下要求：
    //id唯一
    //对添加的学生id与集合中的学生信息进行比较
    //如果该学生id唯一则添加返回 ture
    public static void addStudent(ArrayList<Student> students) {
        Scanner sc = new Scanner(System.in);
        String sid;
        //键盘录入学生信息 id、姓名、年龄、家庭住址
        while (true) {
            System.out.println("学生信息id");
            sid = sc.next();
            boolean flag = contains(sid, students);
            if (!flag) {
                break;
            } else {
                System.out.println("输入的id重复，请重新输入");
            }
        }
        System.out.println("学生姓名");
        String sName = sc.next();
        System.out.println("学生年龄");
        int sAge = sc.nextInt();
        System.out.println("学生家庭住址");
        String address = sc.next();
        Student student = new Student(sid, sName, sAge, address);

        students.add(student);
        System.out.println("学生信息录入成功");
//        if (students.size() == 0) {
//            students.add(student);
//            System.out.println("学生信息添加成功");
//        } else {
//            if (addStudent(student, students)) {
//                students.add(student);
//            } else {
//                System.out.println("输入的学生信息id不唯一，请重新输入");
//            }
//        }
        //根据传入的学生信息中id与学生集合中学生id进行比较
        //如果id唯一则添加该学生进集合
//        for (int i = 0; i < stu.size(); i++) {
//            if (!stu.get(i).getName().equals(student.getName())) {
//                stu.add(student);
//                return true;
//            }
//        }
//        return false;
    }

    public static boolean contains(String id, ArrayList<Student> stu) {
        for (int i = 0; i < stu.size(); i++) {
            Student student = stu.get(i);
            if (student.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }
}

