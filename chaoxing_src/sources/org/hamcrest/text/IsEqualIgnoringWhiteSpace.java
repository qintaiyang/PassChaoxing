package org.hamcrest.text;

import io.noties.markwon.ext.latex.C34207e;
import org.hamcrest.Description;
import org.hamcrest.Factory;
import org.hamcrest.Matcher;
import org.hamcrest.TypeSafeMatcher;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class IsEqualIgnoringWhiteSpace extends TypeSafeMatcher<String> {
    private final String string;

    @Factory
    public static Matcher<String> equalToIgnoringWhiteSpace(String str) {
        return new IsEqualIgnoringWhiteSpace(str);
    }

    @Override // org.hamcrest.TypeSafeMatcher
    public void describeMismatchSafely(String str, Description description) {
        description.appendText("was  ").appendText(stripSpace(str));
    }

    @Override // org.hamcrest.SelfDescribing
    public void describeTo(Description description) {
        description.appendText("equalToIgnoringWhiteSpace(").appendValue(this.string).appendText(")");
    }

    @Override // org.hamcrest.TypeSafeMatcher
    public boolean matchesSafely(String str) {
        return stripSpace(this.string).equalsIgnoreCase(stripSpace(str));
    }

    public String stripSpace(String str) {
        StringBuilder sb2 = new StringBuilder();
        boolean z11 = true;
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (Character.isWhitespace(cCharAt)) {
                if (!z11) {
                    sb2.append(C34207e.f129636e);
                }
                z11 = true;
            } else {
                sb2.append(cCharAt);
                z11 = false;
            }
        }
        return sb2.toString().trim();
    }

    public IsEqualIgnoringWhiteSpace(String str) {
        if (str != null) {
            this.string = str;
            return;
        }
        throw new IllegalArgumentException("Non-null value required by IsEqualIgnoringCase()");
    }
}
