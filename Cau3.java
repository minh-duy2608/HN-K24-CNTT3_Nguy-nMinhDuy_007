import java.util.*;

public class Cau3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập input:");
        String s = sc.nextLine();

        if (s.trim().isEmpty()) {
            System.out.println("Lỗi: Chuỗi không hợp lệ");
            return;
        }

        Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()) {

            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else if (c == ')' || c == ']' || c == '}') {

                if (stack.isEmpty()) {
                    System.out.println("Result: false");
                    return;
                }

            }
        }
        
    }
}