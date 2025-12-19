package exceptionDome;

public class Student {
    /**
     * 姓名的长度在3~10之间
     * * 年龄的范围18-40
     * * 超出这个范围是异常数据不能赋值，
     * * 需要重新录入一次，一直录到正确为止
     * *
     * * 需要考虑用户在键盘录入时的所有情况
     * * 比如：录入年龄超出范围，录入年龄时出现abc等情况
     */
    private String name;
    private int age;

    public Student() {
    }

    public Student(String name, int age) {
        int len = name.length();
        if (len < 3 || len > 10) {
            throw new RuntimeException();
        }

        if (age < 18 || age > 40) {
            throw new RuntimeException();
        }

        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        int len = name.length();
        if (len < 3 || len > 10) {
            throw new RuntimeException();
        }
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 18 || age > 40) {
            throw new RuntimeException();
        }
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
