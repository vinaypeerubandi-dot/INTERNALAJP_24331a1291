class Student{
    String name;
    int rollno;
    double marks1,marks2,marks3;
    Student(String name,int ro1lno,double marks1,double marks2,double marks3){
        this.name=name;
        this.rollno=rollno;
        this.marks1=marks1;
        this.marks2=marks2;
        this.marks3=marks3;
    }
    double calculateAverage(){
        return calculateTotal()
    }
    void display(){
        System.out.println("Student Name:"+name);
        System.out.println("rollno:"+rollno);
        System.out.println("Total Marks:"+calculateTotal());
        System.out.println("Average Marks:"+calculateAverage());
    }
    public class main{
        public static void main(String[]args){
            Student s=new Student("kowshik",102,80,70,95);
            s.display();
        }
    }
}
