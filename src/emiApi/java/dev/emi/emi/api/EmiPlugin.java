package dev.emi.emi.api;

/** Compile-time stub for {@code dev.emi.emi.api.EmiPlugin}. */
public interface EmiPlugin {
    default void initialize(EmiInitRegistry registry) {}

    void register(EmiRegistry registry);
}
