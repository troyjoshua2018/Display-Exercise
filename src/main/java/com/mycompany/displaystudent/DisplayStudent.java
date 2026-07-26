/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.displaystudent;

/**
 *
 * @author troyj
 */
public class DisplayStudent {

    public static void main(String[] args) {
        
        DisplayStudent("Mike",19);
        
        double result = CalculateAverage(20, 30, 25);
        System.out.println(result);
    }
    public static void DisplayStudent(String name, int age){
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
    public static double CalculateAverage(int a, int b, int c){
        double ave=(a+b+c)/3;
        return ave;
    }
}
