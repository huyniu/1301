package bai1301;

import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static PersonManager manager = new PersonManager();

    public static void main(String[] args) {
        while (true) {
            showMenu();
            System.out.print("Lựa chọn của bạn: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    handleAddPerson();
                    break;
                case "2":
                    handleRemovePerson();
                    break;
                case "3":
                    manager.displayAllPersons();
                    break;
                case "4":
                    System.out.println("Thoát chương trình. Tạm biệt!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng thử lại.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n**************** MENU QUẢN LÝ NGƯỜI DÙNG ****************");
        System.out.println("1. Thêm người dùng");
        System.out.println("2. Xóa người dùng");
        System.out.println("3. Hiển thị danh sách người dùng");
        System.out.println("4. Thoát");
    }

    private static void handleAddPerson() {
        String name = getValidInput("Nhập tên người dùng: ");
        String email = getValidInput("Nhập email người dùng: ");
        String phone = getValidInput("Nhập số điện thoại người dùng: ");

        Person newPerson = new Person(name, email, phone);
        manager.addPerson(newPerson);
    }

    private static void handleRemovePerson() {
        System.out.print("Nhập email người dùng để xóa: ");
        String email = scanner.nextLine().trim();
        if (email.isEmpty()) {
            System.out.println("Email không được để trống!");
        } else {
            manager.removePersonByEmail(email);
        }
    }

    private static String getValidInput(String prompt) {
        String input;
        while (true) {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Vui lòng ko để trống !");
            } else {
                break;
            }
        }
        return input;
    }
}