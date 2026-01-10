package planetlotto;

public enum Rank {
    FIRST(5,false,100_000_000),
    SECOND(4,true,10_000_000),
    THIRD(3,false,1_500_000),
    FOURTH(2,true,500_000),
    FIFTH(1,true,5_000),
    NONE(0, false, 0);

    private final int matchCount;
    private final boolean bonusMatch;
    private final int reward;

    Rank(int matchCount,boolean bonusMatch, int reward) {
        this.matchCount = matchCount;
        this.bonusMatch = bonusMatch;
        this.reward = reward;
    }

    public static Rank of(int matchCount, boolean bonusMatch) {
        for (Rank r : values()) {
            if (r.matchCount == matchCount && r.bonusMatch == bonusMatch) return r;
        }
        return NONE;
    }

    public int reward() {
        return reward;
    }
}