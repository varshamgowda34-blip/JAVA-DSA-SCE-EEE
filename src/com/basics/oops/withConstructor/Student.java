package com.basics.oops.withConstructor;
public class Student {
    //Instance Variables
    int USN;
    String name;
    int marks;
    static String college = "BNMIT";
    Student(int USN, String name, int marks) {
        this.USN = USN;
        this.name = name;
        this.marks = marks;

    }
    void evaluateMarks() {
        if (marks < 45) {
            System.out.println(name + " has FAILED" );
        }else {
            System.out.println(name + " has PASSED");
        }
    }
    void studentDetails(){
        System.out.println(name + "-" + USN + "-" + marks + "-" + college + "-");
    }

    public static void main(String[] args) {
        //object Creation Syntax: ClassName obj = new ClassName();
        Student s1 = new Student (116,"Varsha", 45);
        Student s2 = new Student (67, "Uttam", 100);
        s1.evaluateMarks();
        s2.evaluateMarks();
        s1.studentDetails();
        s2.studentDetails();
    }
}
