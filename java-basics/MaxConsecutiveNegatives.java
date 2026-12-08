public class MaxConsecutiveNegatives {

    public int maxConsecutiveNegatives(int[] numbers) {
        // 由你完成
        int currentCount = 0;
        int maxCount = 0;

        for (int number : numbers){
            if (number < 0){
                currentCount++;
                if (currentCount > maxCount){
                    maxCount = currentCount;
                }
            }
            else {
                currentCount = 0;
            }
        }

        return maxCount;
    }


    public static void main(String[] args){
        int[] numbers = {2, -1, -3, 0, -5, -6, -7, 4};

        MaxConsecutiveNegatives maxConsecutiveNegatives = new MaxConsecutiveNegatives();

        int result = maxConsecutiveNegatives.maxConsecutiveNegatives(numbers);

        System.out.println("连续负数最大个数为：" + result);
    }
}


