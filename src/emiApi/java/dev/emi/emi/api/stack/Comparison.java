package dev.emi.emi.api.stack;

import java.util.Objects;
import java.util.function.Function;

/** Compile-time stub for EMI stack comparison. */
@FunctionalInterface
public interface Comparison {
    boolean compare(EmiStack a, EmiStack b);

    static Comparison compareData(Function<EmiStack, Object> data) {
        return (a, b) -> Objects.equals(data.apply(a), data.apply(b));
    }
}
