package baikha2.presentation;

import baikha2.model.Event;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EventManager {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<Event> events = new ArrayList<>();

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

        while (true) {

            System.out.print("\nNhập tên sự kiện (hoặc 'exit' để thoát): ");
            String name = scanner.nextLine();

            // Thoát chương trình
            if (name.equalsIgnoreCase("exit")) {
                break;
            }

            // Kiểm tra chuỗi rỗng
            if (name.trim().isEmpty()) {
                System.out.println("Can not enter empty string");
                continue;
            }

            LocalDateTime startDate = null;
            LocalDateTime endDate = null;

            // Nhập thời gian bắt đầu
            while (true) {

                try {

                    System.out.print("Nhập thời gian bắt đầu (dd-MM-yyyy HH:mm): ");
                    String startInput = scanner.nextLine();

                    startDate = LocalDateTime.parse(startInput, formatter);

                    break;

                } catch (DateTimeParseException e) {
                    System.out.println("Enter not valid date");
                }
            }

            // Nhập thời gian kết thúc
            while (true) {

                try {

                    System.out.print("Nhập thời gian kết thúc (dd-MM-yyyy HH:mm): ");
                    String endInput = scanner.nextLine();

                    endDate = LocalDateTime.parse(endInput, formatter);

                    // Kiểm tra endDate phải sau startDate
                    if (endDate.isBefore(startDate)) {
                        System.out.println("End date must be after start date");
                        continue;
                    }

                    break;

                } catch (DateTimeParseException e) {
                    System.out.println("Enter not valid date");
                }
            }

            // Thêm sự kiện vào danh sách
            Event event = new Event(name, startDate, endDate);
            events.add(event);

            System.out.println("Event added successfully!");
        }

        // Hiển thị danh sách sự kiện
        System.out.println("\nDanh sách sự kiện:");

        if (events.isEmpty()) {
            System.out.println("No events found.");
        } else {

            for (Event event : events) {
                System.out.println(event);
            }
        }

        scanner.close();
    }
}
