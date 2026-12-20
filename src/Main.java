import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        task 1
        Scanner sc = new Scanner(System.in);
        LockerRoom room = null;
        while (room == null) {
            try {
                int n = Integer.parseInt(sc.nextLine().trim());
                String[] parts = sc.nextLine().trim().split(" ");
                if (parts.length != n) {
                    throw new IllegalArgumentException("need " + n + " sizes");
                }
                LockerRoom newRoom = new LockerRoom(n);
                for (int i = 0; i < n; i++) {
                    newRoom.addLocker(Integer.parseInt(parts[i]));
                }
                room = newRoom;
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        room.printStatus();


// task 2-3
        while (sc.hasNextLine()) {
            try {
                String[] words = sc.nextLine().trim().split(" ");

                if (words[0].equals("put") && words.length == 3) {
                    int size = Integer.parseInt(words[2]);
                    String name = words[1];
                    Student student = new Student(name, size);

                    Locker locker = room.put(student);
                    System.out.println(name + " -> locker " + locker.getNumber() + " (" + locker.getSize() + " l)");
                } else if (words[0].equals("take") && words.length == 2) {
                    String name = words[1];
                    Locker locker = room.take(name);
                    System.out.println(name + " took the bag from locker " + locker.getNumber());
                } else if (words[0].equals("status")) {
                    room.printStatus();
                } else if (words[0].equals("exit")) {
                    break;

                } else if (words[0].equals("where") && words.length == 2) {
                    String name = words[1];
                    Locker foundStudent = room.where(name);
                    System.out.println(name + ": " + "locker " + foundStudent.getNumber());
                } else if (words[0].equals("report")) {
                    room.report();
                } else {
                    System.out.println("Error: unknown command");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
