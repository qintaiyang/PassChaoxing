package org.junit;

import java.util.Arrays;
import org.hamcrest.CoreMatchers;
import org.hamcrest.Matcher;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class Assume {
    public static void assumeFalse(boolean z11) {
        assumeThat(Boolean.valueOf(z11), CoreMatchers.m158109is(Boolean.FALSE));
    }

    public static void assumeNoException(Throwable th2) {
        assumeThat(th2, CoreMatchers.nullValue());
    }

    public static <T> void assumeThat(T t11, Matcher<T> matcher) {
        if (!matcher.matches(t11)) {
            throw new AssumptionViolatedException(t11, matcher);
        }
    }

    public static void assumeTrue(boolean z11) {
        assumeThat(Boolean.valueOf(z11), CoreMatchers.m158109is(Boolean.TRUE));
    }

    public static void assumeFalse(String str, boolean z11) {
        assumeTrue(str, !z11);
    }

    public static void assumeNoException(String str, Throwable th2) {
        assumeThat(str, th2, CoreMatchers.nullValue());
    }

    public static void assumeTrue(String str, boolean z11) {
        if (!z11) {
            throw new AssumptionViolatedException(str);
        }
    }

    @Deprecated
    public Assume() {
    }

    public static void assumeNotNull(Object... objArr) {
        assumeThat(objArr, CoreMatchers.notNullValue());
        assumeThat(Arrays.asList(objArr), CoreMatchers.everyItem(CoreMatchers.notNullValue()));
    }

    public static <T> void assumeThat(String str, T t11, Matcher<T> matcher) {
        if (!matcher.matches(t11)) {
            throw new AssumptionViolatedException(str, t11, matcher);
        }
    }
}
