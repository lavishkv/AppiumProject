package org.example;

public class MethodDemo {
    public static void main(String[] args) {
        MethodDemo md = new MethodDemo();
        md.TextPrint();
        String s1 = md.ReturnTypeMethod();
        System.out.println(s1);
        int int1 = StaticMethodIntReturnType();
        System.out.println(int1);

        MethodDemo2 md2 = new MethodDemo2();
        String MethodValue = md2.getUserData();
        System.out.println(MethodValue);

    }

    public void TextPrint(){
        System.out.println("Hellooo");
    }

    public String ReturnTypeMethod(){
        System.out.println("Heyyyy");
        return "Hiiiii";
    }

    public static int StaticMethodIntReturnType(){
        System.out.println("NullCheck");
        return 0;
    }

}
