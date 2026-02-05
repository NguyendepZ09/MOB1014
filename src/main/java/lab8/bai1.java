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
public class bai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập họ tên sinh viên: ");
        String name = sc.nextLine();

        String trimmedName = name.trim();

        String upperName = trimmedName.toUpperCase();

        int countChars = trimmedName.length();

        System.out.println("Tên sau khi xử lý: " + upperName);
        System.out.println("Số ký tự: " + countChars);
    }
}
