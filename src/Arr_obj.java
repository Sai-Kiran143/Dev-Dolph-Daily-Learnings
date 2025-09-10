class Student{
    int rollno;
    String name;
    int marks;
}
public class Arr_obj {
    public static void main(String[] args) {
        Student s1=new Student();
        Student s2=new Student();
        Student s3=new Student();
        s1.rollno=1;
        s1.name="Sai";
        s1.marks=90;
        s2.rollno=1;
        s2.name="Kiran";
        s2.marks=90;
        s3.rollno=1;
        s3.name="Kumar";
        s3.marks=90;
        Student[] students=new Student[3];
        students[0]=s1;
        students[1]=s2;
        students[2]=s3;
        //Enhanced Loop
        for (Student student : students) {
            System.out.println(student.name);
        }
//        for (int i=0;i< students.length;i++){
//            System.out.println(students[i].name);
        }

    }



