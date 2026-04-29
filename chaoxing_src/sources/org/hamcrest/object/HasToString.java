package org.hamcrest.object;

import org.hamcrest.Factory;
import org.hamcrest.FeatureMatcher;
import org.hamcrest.Matcher;
import org.hamcrest.core.IsEqual;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class HasToString<T> extends FeatureMatcher<T, String> {
    @Factory
    public static <T> Matcher<T> hasToString(Matcher<? super String> matcher) {
        return new HasToString(matcher);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.hamcrest.FeatureMatcher
    public /* bridge */ /* synthetic */ String featureValueOf(Object obj) {
        return featureValueOf2((HasToString<T>) obj);
    }

    public HasToString(Matcher<? super String> matcher) {
        super(matcher, "with toString()", "toString()");
    }

    @Factory
    public static <T> Matcher<T> hasToString(String str) {
        return new HasToString(IsEqual.equalTo(str));
    }

    @Override // org.hamcrest.FeatureMatcher
    /* renamed from: featureValueOf, reason: avoid collision after fix types in other method */
    public String featureValueOf2(T t11) {
        return String.valueOf(t11);
    }
}
