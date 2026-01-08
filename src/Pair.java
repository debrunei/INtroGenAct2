import java.util.Objects;

// ============================
// PART E: Pair + swapPair + buildList
// ============================
class Pair<A, B> {
    private final A first;
    private final B second;

    public Pair(A first, B second) {
        this.first = Objects.requireNonNull(first,  "first cannot be null");
        this.second = Objects.requireNonNull(second,  "second cannot be null");
    }

    public A getFirst() {
        return first;
    }

    public B getSecond() {
        return second;
    }

    @Override
    public String toString() {
        return "(%s, %s)".formatted(first, second);
    }
}