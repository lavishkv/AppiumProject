package org.example;

public class InheritanceChildClass extends InheritanceParentClass {

    public static void main(String[] args) {
        InheritanceChildClass icc = new InheritanceChildClass();
        icc.parentmethod1();
        icc.parentmethod2();
        icc.childmethod1();
        icc.childmethod2();
        System.out.println(InheritanceParentClass.a);
    }

    public void childmethod1(){
        System.out.println("Child Method 1 Executed");
    }

    public void childmethod2(){
        System.out.println("Child Method 2 Executed");
    }
}
