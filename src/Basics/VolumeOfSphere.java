package Basics;


import java.util.Scanner;

public class VolumeOfSphere {
    static void main(String []args) {
        Scanner sc = new Scanner(System.in);
        double radius , volume ;
        double pi = 3.1415 ;
        System.out.print("Enter the value of radius : ");
        radius = sc.nextDouble();
        volume = (4*pi*radius*radius*radius)/3 ;
        System.out.print("The volume of the sphere is : ");
        System.out.print(volume);
    }
}
