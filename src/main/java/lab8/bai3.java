/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab8;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Nguye
 */
public class bai3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = 0;

        while (true) {
            try {
                System.out.print("Nhập tuổi sinh viên: ");
                age = sc.nextInt();

                if (age <= 0) {
                    throw new Exception("Tuổi phải > 0.");
                }

                System.out.println("✔ Tuổi hợp lệ: " + age);
                break;

            } catch (InputMismatchException e) {
                System.out.println("Bạn phải nhập SỐ NGUYÊN");
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("" + e.getMessage());
            } finally {
                System.out.println("Kết thúc quá trình nhập dữ liệu.");
            }
        }
    }
}
