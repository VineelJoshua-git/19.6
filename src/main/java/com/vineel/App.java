package com.vineel;

public class App {

    public static void main(String[] args) {

        Student s1 = new Student(
                102,
                "Vineel",
                "CSE",
                22,
                "vineel@gmail.com"
        );

        StudentDAO dao = new StudentDAO();

        Student s=dao.getStudentById(102);

        System.out.println(s.getName()+"->"+s.getCourse());
        System.out.println(s.getAge());
    }
}