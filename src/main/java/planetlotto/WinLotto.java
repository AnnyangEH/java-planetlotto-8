package planetlotto;

import java.util.List;

public class WinLotto {
    private final Lotto winLotto;
    private final int bonusNumber;

    public WinLotto(Lotto winLotto, int bonusNumber) {
        validate(winLotto.getNumbers(), bonusNumber);
        this.winLotto = winLotto;
        this.bonusNumber = bonusNumber;
    }

    private static void validate(List<Integer> winLotto, int bonusNumber) {
        if (winLotto.contains(bonusNumber))
            throw new IllegalArgumentException("보너스 번호는 로또와 중복될 수 없습니다.");

        if (bonusNumber < 1 || bonusNumber > 30) {
            throw new IllegalArgumentException("보너스 번호 형식입니다.");
        }
    }
}
