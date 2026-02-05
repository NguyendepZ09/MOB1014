/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab8;

import java.util.Scanner;

/**
 *
 * @author Nguye
 */
public class bai2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String id, name, phone, email;

        String regexId = "^SV\\\\d{3}$";
        String regexName = "^[a-zA-ZÀ-ỹ\\s]+$"; 
        String regexPhone = "^0\\d{9}$";
        String regexEmail = "^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,6}$";

        while (true) {
            System.out.print("Nhập mã SV: ");
            id = sc.nextLine();
            if (id.matches(regexId)) break;
            System.out.println("Mã SV không hợp lệ");
        }

        while (true) {
            System.out.print("Nhập họ tên: ");
            name = sc.nextLine();
            if (name.matches(regexName)) break;
            System.out.println(" Họ tên chỉ chứa ký tự chữ và khoảng trắng");
        }

        while (true) {
            System.out.print("Nhập số điện thoại: ");
            phone = sc.nextLine();
            if (phone.matches(regexPhone)) break;
            System.out.println("SĐT phải bắt đầu bằng 0 và có 10 chữ số");
        }

        while (true) {
            System.out.print("Nhập email: ");
            email = sc.nextLine();
            if (email.matches(regexEmail)) break;
            System.out.println("Email không hợp lệ");
        }

        lab8 st = new lab8(id, name, phone, email);
        System.out.println("\n Dữ liệu sinh viên hợp lệ:");
        System.out.println(st);
    }
}
