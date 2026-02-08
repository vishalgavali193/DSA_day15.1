class Person {
    public void role(){};
}
class Student extends Person{
    public void role(){
        System.out.println("To Study and attend classes");
    }

}
class Teacher extends Person{
    public void role(){
        System.out.println("Teach students");
    }
}

class Worker extends Person{
    public void role(){
        System.out.println("Working in factory");
    }
}

class Main{
    public static void main(String[] args) {
        Person p;
        p = new Student();
        p.role();
        p = new Teacher();
        p.role();

        p = new Worker();
        p.role();
    }
}


