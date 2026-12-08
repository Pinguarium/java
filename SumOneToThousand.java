/**
 * 1부터 1000까지의 합계를 구하는 예제
 * - for 반복문으로 1~1000을 차례로 더한다.
 */
public class SumOneToThousand {

    public static void main(String[] args) {
        int sum = 0;

        for (int i = 1; i <= 1000; i++) {
            sum += i;
        }

        System.out.println("1부터 1000까지의 합계: " + sum);
    }
}
