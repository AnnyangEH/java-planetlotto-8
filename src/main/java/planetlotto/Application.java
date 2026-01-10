package planetlotto;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import planetlotto.view.InputView;
import planetlotto.view.OutputView;

public class Application {
    private static EnumMap<? extends Enum, ?> enumMap;

    public static void main(String[] args) {
        int amount;
        while (true) {
            try {
                amount = InputView.askAmount();
                validateAmount(amount);
                break;
            } catch (IllegalArgumentException e) {
                OutputView.printErrorMessage(e.getMessage());
            }
        }
        int purchasedCounts = amount / 500;
        List<Integer> numbers;
        Lotto winLotto;
        while (true) {
            try {
                numbers = InputView.askWinningLotto();
                List<Integer> sortedNumbers = new ArrayList<>(numbers);
                Collections.sort(sortedNumbers);
                winLotto = new Lotto(sortedNumbers);
                break;
            } catch (IllegalArgumentException e) {
                OutputView.printErrorMessage(e.getMessage());
            }
        }

        int bonusNumber;
        while (true) {
            try {
                bonusNumber = InputView.askBonusNumber();
                WinLotto winningLotto = new WinLotto(winLotto, bonusNumber);
                break;
            } catch (IllegalArgumentException e) {
                OutputView.printErrorMessage(e.getMessage());
            }
        }

        List<List<Integer>> lottos = new ArrayList<>();
        LottoResult result = new LottoResult();
        for (int i = 0; i < purchasedCounts; i++) {
            List<Integer> lotto = createLotto();
            lottos.add(lotto);
        }

        OutputView.printPurchasedLottos(lottos);

        for (List<Integer> lotto : lottos) {
            int matchCount = calculateMatchLotto(lotto, winLotto);
            boolean bonusMatch = lotto.contains(bonusNumber);

            Rank rank = Rank.of(matchCount, bonusMatch);
            result.addResult(rank);
        }

        Map<Integer, Integer> realResult = convertEnumMapToIntegerMap(result);

        OutputView.printResult(realResult);


    }

    private static int calculateMatchLotto(List<Integer> lotto, Lotto winLotto) {
        return (int) lotto.stream().filter(winLotto.getNumbers()::contains)
                .count();
    }

    private static void validateAmount(int amount) {
        if (amount < 500 || amount > 2147483500 || amount % 500 != 0) {
            throw new IllegalArgumentException("올바른 구매금액을 입력해 주세요.");
        }
    }

    private static List<Integer> createLotto() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(Lotto.MIN, Lotto.MAX, Lotto.MAX_SIZE);
        List<Integer> sortedNumbers = new ArrayList<>(numbers);

        Collections.sort(sortedNumbers);
        return sortedNumbers;
    }



}