package org.hamcrest.number;

import org.hamcrest.Description;
import org.hamcrest.Factory;
import org.hamcrest.Matcher;
import org.hamcrest.TypeSafeMatcher;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class IsCloseTo extends TypeSafeMatcher<Double> {
    private final double delta;
    private final double value;

    @Factory
    public static Matcher<Double> closeTo(double d11, double d12) {
        return new IsCloseTo(d11, d12);
    }

    @Override // org.hamcrest.TypeSafeMatcher
    public void describeMismatchSafely(Double d11, Description description) {
        description.appendValue(d11).appendText(" differed by ").appendValue(Double.valueOf(actualDelta(d11)));
    }

    @Override // org.hamcrest.SelfDescribing
    public void describeTo(Description description) {
        description.appendText("a numeric value within ").appendValue(Double.valueOf(this.delta)).appendText(" of ").appendValue(Double.valueOf(this.value));
    }

    @Override // org.hamcrest.TypeSafeMatcher
    public boolean matchesSafely(Double d11) {
        return actualDelta(d11) <= 0.0d;
    }

    public IsCloseTo(double d11, double d12) {
        this.delta = d12;
        this.value = d11;
    }

    private double actualDelta(Double d11) {
        return Math.abs(d11.doubleValue() - this.value) - this.delta;
    }
}
