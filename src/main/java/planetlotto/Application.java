package planetlotto;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import planetlotto.view.InputView;
import planetlotto.view.OutputView;

public class Application {
    public static void main(String[] args) {
        int amount;
        while (true) {
            try {
                amount = InputView.askAmount();
                validateAmount(amount);
                break;
            }catch (IllegalArgumentException e) {
                OutputView.printErrorMessage(e.getMessage());
            }
        }
        List<Integer> numbers;
        Lotto winLotto;
        while (true) {
            try {
                numbers = InputView.askWinningLotto();
                List<Integer> sortedNumbers = new ArrayList<>(numbers);
                Collections.sort(sortedNumbers);
                winLotto = new Lotto(sortedNumbers);
                break;
            }catch (IllegalArgumentException e) {
                OutputView.printErrorMessage(e.getMessage());
            }
        }

        int bonusNumber;
        while (true) {
            try {
                bonusNumber = InputView.askBonusNumber();
                WinLotto winningLotto = new WinLotto(winLotto, bonusNumber);
                break;
            }catch (IllegalArgumentException e) {
                OutputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private static void validateAmount(int amount) {
        if (amount < 500 || amount > 2147483500 || amount % 500 != 0) {
            throw new IllegalArgumentException("올바른 구매금액을 입력해 주세요.");
        }
    }
}
