/**
 * 1부터 100까지의 합계를 구하는 예제
 * - for 반복문으로 1~100을 차례로 더한다.
 */
public class SumOneToHundred {

    public static void main(String[] args) {
        int sum = 0;

        for (int i = 1; i <= 100; i++) {
            sum += i;
        }

        System.out.println("1부터 100까지의 합계: " + sum);
    }
}
