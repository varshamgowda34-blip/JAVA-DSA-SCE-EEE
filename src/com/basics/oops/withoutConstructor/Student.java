package com.basics.oops.withoutConstructor;

public class Student {
    //Instance Variables
    int USN;
    String name;
    int marks;
    void evaluateMarks(){
        if (marks < 45){
            System.out.println(name + " has FAILED" );
        }else {
            System.out.println(name + " has PASSED");
        }
    }

    public static void main(String[] args) {
        //object Creation Syntax: ClassName obj = new ClassName();
        Student s1 = new Student();
        s1.USN = 116;
        s1.name = "Varsha";
        s1.marks = 50;
        Student s2 = new Student();
        s2.USN = 067;
        s2.name = "Uttam";
        s2.marks = 100;
        s1.evaluateMarks();
        s2.evaluateMarks();
    }
}
