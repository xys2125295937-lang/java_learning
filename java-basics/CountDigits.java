//写一个方法 countDigits(int number)，统计非负整数的十进制位数。例如：`507` 返回 3，`0` 返回 1。

public class CountDigits {
    public int countDigits(int number){
        int count = 0;

        if (number == 0)
            return 1;

        while (number != 0){
            number = number/10;
            count++;
        }
        return count;
    }


    public static void main(String[] arg ){
        CountDigits countDigits = new CountDigits();

        int result1 = countDigits.countDigits(0);
        int result2 = countDigits.countDigits(1000);

        System.out.println(result1);
        System.out.println(result2);
    }
}

