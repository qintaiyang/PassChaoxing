package org.hamcrest.core;

import java.lang.reflect.Array;
import org.hamcrest.BaseMatcher;
import org.hamcrest.Description;
import org.hamcrest.Factory;
import org.hamcrest.Matcher;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class IsEqual<T> extends BaseMatcher<T> {
    private final Object expectedValue;

    private static boolean areArrayElementsEqual(Object obj, Object obj2) {
        for (int i11 = 0; i11 < Array.getLength(obj); i11++) {
            if (!areEqual(Array.get(obj, i11), Array.get(obj2, i11))) {
                return false;
            }
        }
        return true;
    }

    private static boolean areEqual(Object obj, Object obj2) {
        return obj == null ? obj2 == null : (obj2 == null || !isArray(obj)) ? obj.equals(obj2) : isArray(obj2) && areArraysEqual(obj, obj2);
    }

    @Factory
    public static <T> Matcher<T> equalTo(T t11) {
        return new IsEqual(t11);
    }

    @Override // org.hamcrest.SelfDescribing
    public void describeTo(Description description) {
        description.appendValue(this.expectedValue);
    }

    @Override // org.hamcrest.Matcher
    public boolean matches(Object obj) {
        return areEqual(obj, this.expectedValue);
    }

    public IsEqual(T t11) {
        this.expectedValue = t11;
    }

    private static boolean areArrayLengthsEqual(Object obj, Object obj2) {
        if (Array.getLength(obj) == Array.getLength(obj2)) {
            return true;
        }
        return false;
    }

    private static boolean areArraysEqual(Object obj, Object obj2) {
        if (areArrayLengthsEqual(obj, obj2) && areArrayElementsEqual(obj, obj2)) {
            return true;
        }
        return false;
    }

    private static boolean isArray(Object obj) {
        return obj.getClass().isArray();
    }
}
