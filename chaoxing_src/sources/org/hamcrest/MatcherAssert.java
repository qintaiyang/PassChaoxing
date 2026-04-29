package org.hamcrest;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class MatcherAssert {
    public static <T> void assertThat(T t11, Matcher<? super T> matcher) {
        assertThat("", t11, matcher);
    }

    public static <T> void assertThat(String str, T t11, Matcher<? super T> matcher) {
        if (matcher.matches(t11)) {
            return;
        }
        StringDescription stringDescription = new StringDescription();
        stringDescription.appendText(str).appendText("\nExpected: ").appendDescriptionOf(matcher).appendText("\n     but: ");
        matcher.describeMismatch(t11, stringDescription);
        throw new AssertionError(stringDescription.toString());
    }

    public static void assertThat(String str, boolean z11) {
        if (!z11) {
            throw new AssertionError(str);
        }
    }
}
