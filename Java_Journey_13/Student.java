public class Student {
    static final class College{
        void display(){
            System.out.println("He is a brilliant student");
        }
    }
     public static void main(String[] args) {
        Student.College obj = new Student.College();
        obj.display();
    }
}
