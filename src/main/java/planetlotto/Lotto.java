package planetlotto;

import java.util.HashSet;
import java.util.List;

public class Lotto {
    public static final int MAX_SIZE = 5;
    public static final int MIN = 1;
    public static final int MAX = 30;

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != MAX_SIZE) {
            throw new IllegalArgumentException("틀린 로또 형식입니다.");
        }

        HashSet<Integer> uniqueNumbers = new HashSet<>(numbers);
        if (uniqueNumbers.size() != numbers.size()) {
            throw new IllegalArgumentException("로또는 중복될 수 없습니다.");
        }

        boolean outRange = numbers.stream().anyMatch(n -> n < MIN || n > MAX);
        if (outRange) {
            throw new IllegalArgumentException("로또 범위를 넘어선 숫자입니다.");
        }
    }

    public List<Integer> getNumbers() {
        return numbers;
    }
}
