import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double salary;
        String result;
        int count = 0;
        double sum = 0;
        double avgSalery;
        double maxSalery = Double.MIN_VALUE;
        double minSalery = Double.MAX_VALUE;
        double bonus;
        double totalBonus = 0;
        while (true) {
            System.out.println("******************* MENU NHẬP LƯƠNG *******************");
            System.out.println("1. Nhập lương nhân viên ");
            System.out.println("2. Hiển thị thống kê ");
            System.out.println("3. Tính tổng số tiền thưởng cho nhân viên");
            System.out.println("4. Thoát");

            System.out.println("Nhập vào lựa chọn của bạn: ");
            int choice = Integer.parseInt(sc.nextLine());
            while (choice < 1 || choice > 4) {
                System.err.println("Lựa chọn ko hợp lệ vui lòng nhập lại: ");
                choice = Integer.parseInt(sc.nextLine());
            }

            switch (choice) {
                case 1:
                    while (true) {
                        System.out.println("Nhập vào lương nhân viên (Nhập -1 để kết thúc): ");
                        salary = Double.parseDouble(sc.nextLine());
                        if (salary == -1) {
                            break;
                        }
                        while (salary < 0 || salary > 500000000) {
                            System.err.println("Lương nhân viên ko hợp lệ");
                            salary = Double.parseDouble(sc.nextLine());
                        }
                        count++;
                        sum += salary;
                        if (maxSalery < salary) {
                            maxSalery = salary;
                        }
                        if (minSalery > salary) {
                            minSalery = salary;
                        }

                        if (salary < 5000000) {
                            result = "Thu nhập thấp";
                            bonus = salary * 0.05;
                        } else if (salary < 15000000) {
                            result = "Thu nhập trung bình";
                            bonus = salary * 0.10;
                        } else if (salary < 50000000) {
                            result = "Thu nhập khá";
                            bonus = salary * 0.15;
                        } else {
                            result = "Thu nhập cao";
                            bonus = salary * 0.25;
                        }
                        totalBonus += bonus;
                        System.out.println("Phân loại thu nhập: " + result);

                    }
                    break;
                case 2:
                    System.out.println("----- Thống kê -----");
                    if (count == 0) {
                        System.out.println("Chưa có dữ liệu!");
                    } else {
                        avgSalery = sum / count;
                        System.out.printf("Số nhân viên: %d \n Tổng lương: %2f \n Lương trung bình: %2f \n Lương cao nhất: %2f \n Lương thấp nhất: %2f \n",
                                count, sum, avgSalery, maxSalery, minSalery);
                    }
                    break;
                case 3:
                    System.out.println("----- THƯỞNG NHÂN VIÊN -----");
                    System.out.printf("Tổng số tiền thưởng: %.0f VNĐ%n", totalBonus);
                    break;
                case 4:
                    System.exit(0);

            }
        }
    }
}