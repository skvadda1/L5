class Parent {
    int age,id;
    String name;
    void naming(String name)
    {
        System.out.println("Name: " + name);
    }
}
class Child extends Parent{
    void ageN(int age){
        System.out.println("Age of Student is: " + age);
    }
}
class L5_activity1 {
    public static void main(String[] args) {
        Child s= new Child(); 
        s.naming("Sathvik");
        s.ageN(15);
    }
}
