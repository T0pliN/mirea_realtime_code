package pack_2;

import java.lang.*;
import java.util.Scanner;

public class TestBall {
    public static void main(String[] args) {
        double x = 0, y = 0;
        double xDisp = 0, yDisp = 0;
        Ball basketball = new Ball (5.0,6.0);
        Scanner sc = new Scanner(System.in);
        System.out.println("Координата x: " + basketball.getX() + " Координата y: " + basketball.getY());
        System.out.println("Введите новые координаты: ");
        x = sc.nextDouble();
        y = sc.nextDouble();
        basketball.setXY(x, y);
        System.out.println("Координата x: " + x + " Координата y: " + y);
        System.out.println("Введите перемещение по координатам: ");
        xDisp = sc.nextDouble();
        yDisp = sc.nextDouble();
        double x1 = x + xDisp;
        double y1 = y + yDisp;
        System.out.println("Координата x: " + x1 + " Координата y: " + y1);
    }
}
