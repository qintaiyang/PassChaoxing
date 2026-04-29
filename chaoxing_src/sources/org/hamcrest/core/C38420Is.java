package org.hamcrest.core;

import org.hamcrest.BaseMatcher;
import org.hamcrest.Description;
import org.hamcrest.Factory;
import org.hamcrest.Matcher;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: org.hamcrest.core.Is */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C38420Is<T> extends BaseMatcher<T> {
    private final Matcher<T> matcher;

    @Factory
    /* renamed from: is */
    public static <T> Matcher<T> m158118is(Matcher<T> matcher) {
        return new C38420Is(matcher);
    }

    @Factory
    /* renamed from: is */
    public static <T> Matcher<T> m158117is(T t11) {
        return m158118is(IsEqual.equalTo(t11));
    }

    @Override // org.hamcrest.BaseMatcher, org.hamcrest.Matcher
    public void describeMismatch(Object obj, Description description) {
        this.matcher.describeMismatch(obj, description);
    }

    @Override // org.hamcrest.SelfDescribing
    public void describeTo(Description description) {
        description.appendText("is ").appendDescriptionOf(this.matcher);
    }

    @Override // org.hamcrest.Matcher
    public boolean matches(Object obj) {
        return this.matcher.matches(obj);
    }

    public C38420Is(Matcher<T> matcher) {
        this.matcher = matcher;
    }

    @Factory
    @Deprecated
    /* renamed from: is */
    public static <T> Matcher<T> m158116is(Class<T> cls) {
        return m158118is(IsInstanceOf.instanceOf(cls));
    }

    @Factory
    public static <T> Matcher<T> isA(Class<T> cls) {
        return m158118is(IsInstanceOf.instanceOf(cls));
    }
}
