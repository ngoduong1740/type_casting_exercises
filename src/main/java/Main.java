import Exercises.*;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("Chọn bài tập 1-5 (nhấn 0 để thoát): ");
            int number = scanner.nextInt();

            if (number == 0) {
                System.out.println("Thoát!");
                break;
            }

            if (number < 1 || number > 5) {
                System.out.println("Vui lòng chọn trong khoảng 1-5.");
                continue;
            }

            switch (number) {
                case 1:
                    Exercise_01.Solution();
                    break;
                case 2:
                    Exercise_02.Solution();
                    break;
                case 3:
                    Exercise_03.Solution();
                    break;
                case 4:
                    Exercise_04.Solution();
                    break;
                case 5:
                    Exercise_05.Solution();
                    break;
            }
        }
    }
}
