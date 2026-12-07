//输入 [2, 3, 5]，要求返回 [2, 5, 10]。它与上面的求和几乎相同：
// 求和只保留最终结果；这道题需要把每一轮的累加结果都存下来。遍历一次即可，时间复杂度为 O(n)。

import java.util.Arrays;

public class RunningSum {
    public int[] runningSum(int[] numbers) {
        int[] result = new int[numbers.length];
        int total = 0;

        // 在这里补全循环
        for(int index = 0 ;index < numbers.length ;index++){
            total += numbers[index];
            result[index] = total;
        }
        return result;
    }

    public static void main(String[] args){
        int[] number = {2,4,1,3};
        RunningSum runningSum = new RunningSum();
        int[] result = runningSum.runningSum(number);
        System.out.println(Arrays.toString(result));
    }
}
