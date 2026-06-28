package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập vào độ dài 3 cạnh tam giác: ");
        int sideTriangle1 = Integer.parseInt(sc.nextLine());
        int sideTriangle2 = Integer.parseInt(sc.nextLine());
        int sideTriangle3 = Integer.parseInt(sc.nextLine());
        if (sideTriangle1 + sideTriangle2 <= sideTriangle3 || sideTriangle1 + sideTriangle3 <= sideTriangle2 || sideTriangle2 + sideTriangle3 <= sideTriangle1 || sideTriangle1 <= 0 || sideTriangle2 <= 0 || sideTriangle3 <= 0) {
            System.out.println("Ba cạnh không tạo thành tam giác");
        } else if (sideTriangle1 == sideTriangle2 && sideTriangle1 == sideTriangle3) {
            System.out.println("Ba cạnh tạo thành tam giác đều");
        } else if (sideTriangle1 == sideTriangle2 || sideTriangle1 == sideTriangle3 || sideTriangle2 == sideTriangle3) {
            System.out.println("Ba cạnh tạo thành tam giác cân");
        } else if (sideTriangle1 * sideTriangle1 == sideTriangle2 * sideTriangle2 + sideTriangle3 * sideTriangle3 || sideTriangle3 * sideTriangle3 == sideTriangle2 * sideTriangle2 + sideTriangle1 * sideTriangle1 || sideTriangle2 * sideTriangle2 == sideTriangle1 * sideTriangle1 + sideTriangle3 * sideTriangle3) {
            System.out.println("Ba cạnh tạo thành tam giác vuông");
        } else {
            System.out.println("Ba cạnh tạo thành tam giác thường");
        }
    }
}