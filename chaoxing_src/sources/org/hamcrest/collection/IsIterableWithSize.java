package org.hamcrest.collection;

import java.util.Iterator;
import org.hamcrest.Factory;
import org.hamcrest.FeatureMatcher;
import org.hamcrest.Matcher;
import org.hamcrest.core.IsEqual;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class IsIterableWithSize<E> extends FeatureMatcher<Iterable<E>, Integer> {
    @Factory
    public static <E> Matcher<Iterable<E>> iterableWithSize(Matcher<? super Integer> matcher) {
        return new IsIterableWithSize(matcher);
    }

    public IsIterableWithSize(Matcher<? super Integer> matcher) {
        super(matcher, "an iterable with size", "iterable size");
    }

    @Factory
    public static <E> Matcher<Iterable<E>> iterableWithSize(int i11) {
        return iterableWithSize((Matcher<? super Integer>) IsEqual.equalTo(Integer.valueOf(i11)));
    }

    @Override // org.hamcrest.FeatureMatcher
    public Integer featureValueOf(Iterable<E> iterable) {
        Iterator<E> it = iterable.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            i11++;
            it.next();
        }
        return Integer.valueOf(i11);
    }
}
