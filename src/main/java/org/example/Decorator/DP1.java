package org.example.Decorator;

public class DP1 {
    public static void main(String[] args) {
        InterfaceStudent student = new Decorator2(
                new Decorator1(
                        new Student()));
        student.getStudent();
    }
}

@FunctionalInterface
interface InterfaceStudent {
    void getStudent();
}

class Student implements InterfaceStudent {
    @Override
    public void getStudent() {
        System.out.println("Hi My Name Is Om!");
    }
}

abstract class StudentDecorator implements InterfaceStudent {
    protected final InterfaceStudent wrappedStudent;

    protected StudentDecorator(InterfaceStudent wrappedStudent) {
        this.wrappedStudent = wrappedStudent;
    }
}

class Decorator1 extends StudentDecorator {
    public Decorator1(InterfaceStudent wrappedStudent) {
        super(wrappedStudent);
    }

    @Override
    public void getStudent() {
        System.out.println("Dec 1 Called");
        wrappedStudent.getStudent();
        System.out.println("Dec 1 Ended");
    }
}

class Decorator2 extends StudentDecorator {
    public Decorator2(InterfaceStudent wrappedStudent) {
        super(wrappedStudent);
    }

    @Override
    public void getStudent() {
        System.out.println("Dec 2 Called");
        wrappedStudent.getStudent();
        System.out.println("Dec 2 Ended");
    }
}