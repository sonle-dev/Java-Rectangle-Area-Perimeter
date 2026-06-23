package rectangle_area_perimeter;
import java.util.Scanner;

public class RectangleAreaPerimeter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //  Nhập dữ liệu chiều rộng và chiều cao
        System.out.print("Enter width: ");
        float width = Float.parseFloat(scanner.nextLine());

        System.out.print("Enter height: ");
        float height = Float.parseFloat(scanner.nextLine());

        //  Tính toán diện tích
        float area = width * height;
        float perimeter = 2 * (width + height);

        //  In kết quả ra màn hình
        System.out.printf("Diện tích : %.2f\n", area);
        System.out.printf("Chu vi : %.2f\n", perimeter);

    }
}