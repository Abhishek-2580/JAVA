class Student{
    Student(){
        System.out.println("Default");
        }
    Student(int x,int y){
    
        System.out.println(x+"\n"+y);
    }
    void fun(){
        System.out.print("I am a student of itm university");

    }

}
class First{
    public static void main(String[] args) {
        Student s=new Student(10,2);
        s.fun();
    }
}