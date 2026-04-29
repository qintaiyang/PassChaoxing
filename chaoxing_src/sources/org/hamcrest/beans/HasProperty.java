package org.hamcrest.beans;

import org.hamcrest.Description;
import org.hamcrest.Factory;
import org.hamcrest.Matcher;
import org.hamcrest.TypeSafeMatcher;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class HasProperty<T> extends TypeSafeMatcher<T> {
    private final String propertyName;

    @Override // org.hamcrest.TypeSafeMatcher
    public boolean matchesSafely(T t11) {
        return PropertyUtil.getPropertyDescriptor(this.propertyName, t11) != null;
    }

    @Factory
    public static <T> Matcher<T> hasProperty(String str) {
        return new HasProperty(str);
    }

    @Override // org.hamcrest.TypeSafeMatcher
    public void describeMismatchSafely(T t11, Description description) {
        description.appendText("no ").appendValue(this.propertyName).appendText(" in ").appendValue(t11);
    }

    @Override // org.hamcrest.SelfDescribing
    public void describeTo(Description description) {
        description.appendText("hasProperty(").appendValue(this.propertyName).appendText(")");
    }

    public HasProperty(String str) {
        this.propertyName = str;
    }
}
