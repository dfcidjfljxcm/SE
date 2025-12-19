package day09;

import java.util.Scanner;

public class Test1 {
    public static void main(String[] args) {
        /**
         * 定义数组存储3个学生对象。
         *学生的属性：学号，姓名，年龄。
         *要求1：添加的时候需要进行学号的唯一性判断。
         *要求2：添加完毕之后，遍历所有学生信息。
         *要求3：通过id删除学生信息
         *如果存在，则删除，如果不存在，则提示删除失败。
         *要求4：删除完毕之后，遍历所有学生信息。
         *	要求5：id为2的学生，年龄+1岁
         */
        Student[] studentsArray = new Student[10];
        Student student1 = new Student(1, "张三", 22);
        Student student2 = new Student(2, "ls", 28);
        Student student3 = new Student(3, "wwu", 24);
        studentsArray[0] = student1;
        studentsArray[1] = student2;
        studentsArray[2] = student3;
        //添加学生信息
        Scanner scanner = new Scanner(System.in);

//        while (true) {
//            Student student = new Student(scanner.nextInt(), scanner.next(), scanner.nextInt());
//            for(int i=0; i<studentsArray.length; i++) {
//                if(student.getId()==studentsArray[i].getId()) {
//                    System.out.println("输入的学生信息中id重复请重新输入");
//                }else {
//                    studentsArray
//                }
//            }
//        }
        Student student=new Student();
        while (true) {
            //输入学生信息
            int idSc = scanner.nextInt();
            String nameSc = scanner.next();
            int ageSc = scanner.nextInt();
            for (int i = 0; i < studentsArray.length; i++) {
                if (studentsArray[i].getId() == idSc) {
                    System.out.println("输入的学生信息重复，请重新输入");
                    break;
                }else {
                    student.setId(idSc);
                    student.setName(nameSc);
                    student.setAge(ageSc);
                }
            }
        }


    }
}
