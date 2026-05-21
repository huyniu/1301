package bai1301;

import java.util.LinkedList;
import java.util.List;

public class PersonManager {
    private List<Person> personList;

    public PersonManager() {
        this.personList = new LinkedList<>();
    }


    public void addPerson(Person person) {
        personList.add(person);
        System.out.println("Người dùng đã được thêm thành công.");
    }

    public void removePersonByEmail(String email) {
        boolean isRemoved = false;
        // Sử dụng vòng lặp for-each để tìm và xóa
        for (Person person : personList) {
            if (person.getEmail().equalsIgnoreCase(email)) {
                personList.remove(person);
                isRemoved = true;
                break;
            }
        }

        if (isRemoved) {
            System.out.println("Người dùng đã được xóa thành công.");
        } else {
            System.out.println("Không tìm thấy người dùng với email này.");
        }
    }

    public void displayAllPersons() {
        if (personList.isEmpty()) {
            System.out.println("Danh sách người dùng đang trống.");
            return;
        }

        System.out.println("\nDanh sách người dùng:");
        for (Person person : personList) {
            System.out.println(person.toString());
        }
    }
}