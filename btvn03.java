import java.util.Scanner;

public class btvn03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Hãy nhập vào số lượng phần tử: ");
        int size = scanner.nextInt();
        int [] arr = new int[size];

        // Nhập mảng
        System.out.println("Nhập lần lượt các phần tử: ");
        for (int i= 0; i < size; i++){
            System.out.printf("Phần tử thứ " + (i+1)+ ": ");
            arr[i] = scanner.nextInt();
        }

        // Sử dụng thuật toán bullle sort
        int n = arr.length;
        boolean swapped;
        for (int i = 0; i < n - 1; i++){
            swapped = false;
            for(int j = 0; j < n - i - 1; j++){
                if (arr[j] < arr[j+1]) {
                    // hoán đổi vị trí giữa arr[j] và arr[j+1]
                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
                swapped = true;
                }
            }
            // Nếu không có hoán đổi, mảng đã hoàn thành
            if (!swapped) break;
        }
        System.out.println("Mảng đã được sắp xếp theo thứ tự giảm dần:");
        for (int value : arr) {
            System.out.print( value +" ");
        }
    }
}
