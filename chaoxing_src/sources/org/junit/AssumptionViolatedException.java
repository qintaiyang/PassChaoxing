package org.junit;

import org.hamcrest.Matcher;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class AssumptionViolatedException extends org.junit.internal.AssumptionViolatedException {
    private static final long serialVersionUID = 1;

    public <T> AssumptionViolatedException(T t11, Matcher<T> matcher) {
        super((Object) t11, (Matcher<?>) matcher);
    }

    public <T> AssumptionViolatedException(String str, T t11, Matcher<T> matcher) {
        super(str, t11, matcher);
    }

    public AssumptionViolatedException(String str) {
        super(str);
    }

    public AssumptionViolatedException(String str, Throwable th2) {
        super(str, th2);
    }
}
