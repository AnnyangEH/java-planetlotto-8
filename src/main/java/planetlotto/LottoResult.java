package planetlotto;

import java.util.Collection;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class LottoResult {

    private final Map<Rank, Integer> resultCounts;

    public LottoResult() {
        this.resultCounts = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            resultCounts.put(rank, 0);
        }
    }

    public void addResult(Rank rank) {
        resultCounts.put(rank, resultCounts.get(rank) + 1);
    }

    public int getCount(Rank rank) {
        return resultCounts.get(rank);
    }

    public static <Rank extends Enum<Rank>,Integer > Map < Integer, Integer > convertEnumMapToIntegerMap(EnumMap < Rank, Integer > enumMap) {
        Map<Integer, Integer> resultMap = new HashMap<>();

        for (Map.Entry<Rank, Integer> entry : resultCounts.entrySet()) {
            Integer keyAsInt = entry.getKey().o
            Integer value = entry.getValue();
            resultMap.put(keyAsInt, value);
        }

        return resultMap;
    }
}