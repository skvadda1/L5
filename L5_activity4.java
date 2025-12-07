class L5_activity4 {
    int age;
    L5_activity4(int age){
        //age = age;
        this.age = age;//keyword .this will take the actual value 24 and not assign the value age.
    }
    public static void main(String[] args) {
        L5_activity4 obj = new L5_activity4(24);
        System.out.println("obj.age = " + obj.age);
    }
}
