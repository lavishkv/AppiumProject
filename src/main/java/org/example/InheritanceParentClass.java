package org.example;

public class InheritanceParentClass {

    public static int a = 5;
    public static double b= 6.0;
    public static char c = 'd';
    public static String d = "Hello";
    int e = 5;
    public int f = 10;

    public static void main(String[] args) {
        System.out.println("Integer Value: " + a);
        System.out.println("Double Value: " + b);
        System.out.println("Character Value: " + c);
        System.out.println("String Value: " + d);
        InheritanceParentClass ipc = new InheritanceParentClass();
        int dc = ipc.e;
        System.out.println(dc);
    }

    public void parentmethod1(){
        System.out.println("Method 1 Executed");
    }

    public void parentmethod2(){
        System.out.println("Method 2 Executed");
    }

}

/*
If Variable or Method are static, We will call them directly.
Within the same class and in main method
        For method - methodname();
For variable - variable;

In different class
For method - classname.methodname();
For variable - classname.variable;

If Variable or Method are not static, We need to create instance of the class
Within the same class and in main method
        For method -
Classname objname = new Classname();
objname.methodname();
For variable -
Classname objname = new Classname();
objname.variablename;

In different class
For method -
OtherClassname objname = new OtherClassname();
objname.methodname();

For variable - classname.variable;
OtherClassname objname = new OtherClassname();
objname.variablename;
*/
