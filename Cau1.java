import java.util.*;
import java.util.Scanner;

public class Cau1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> list = new ArrayList<>();
        System.out.print("Nhập số lượng: ");
        int n = sc.nextInt();
        if(n<=0){
            System.out.println("Phần tử không hợp lệ");
            return;
        }

        for(int i=0;i<n;i++){
            list.add(sc.nextInt());
        }

        //Tìm số lớn nhất
        int max = list.get(0);
        for(int num:list){
            if(num>max){
                max = num;
            }
        }

        //Hiển thị theo thứ tự tặng dần
        for(int i = 0;i<list.size()-1;i++){
            for(int j = 0;j<list.size()-i-1;j++){
                if(list.get(j)>list.get(j+1)){
                    int temp = list.get(j);
                    list.set(j,list.get(j+1));
                    list.set(j+1,temp);
                }
            }
        }

        //Tính giá trị trung bình
        double sum = 0;
        int even = 0;
        int odd = 0;
        for(int num:list){
            sum+=num;
            if(num%2==0)
                even++;
            else
                odd++;
            }
        double avg = sum/list.size();
        System.out.println("Max:"+ max);
        System.out.print("Sorted list:");
        for(int num:list){
            System.out.print(" " + num);
        }
        System.out.println("");
        System.out.println("Average "+avg);
        System.out.println("Even:"+even);
        System.out.println("Odd:"+odd);
        }
    }

