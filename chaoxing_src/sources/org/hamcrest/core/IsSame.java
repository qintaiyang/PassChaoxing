package org.hamcrest.core;

import org.hamcrest.BaseMatcher;
import org.hamcrest.Description;
import org.hamcrest.Factory;
import org.hamcrest.Matcher;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class IsSame<T> extends BaseMatcher<T> {
    private final T object;

    @Factory
    public static <T> Matcher<T> sameInstance(T t11) {
        return new IsSame(t11);
    }

    @Factory
    public static <T> Matcher<T> theInstance(T t11) {
        return new IsSame(t11);
    }

    @Override // org.hamcrest.SelfDescribing
    public void describeTo(Description description) {
        description.appendText("sameInstance(").appendValue(this.object).appendText(")");
    }

    @Override // org.hamcrest.Matcher
    public boolean matches(Object obj) {
        return obj == this.object;
    }

    public IsSame(T t11) {
        this.object = t11;
    }
}
