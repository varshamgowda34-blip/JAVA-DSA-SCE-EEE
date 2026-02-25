package com.basics.oops.thisKeywordExample;

public class Demo {
    // Instance Variable
    int i;
    void change(int i){
        //To remove ambiguity we use this keyword
        this.i = i; //Ambiguity - Confusion
    }
    void display(){
        System.out.println("The value of i is:" + i);
    }

    public static void main(String[] args) {
        Demo obj =  new Demo();
        obj.change(10);
        obj.display();
    }
}
