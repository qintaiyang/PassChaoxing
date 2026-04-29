package kotlin.text;

import java.util.Locale;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.text.y0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36706y0 {
    @NotNull
    /* renamed from: a */
    public static final String m150544a(char c11) {
        String strValueOf = String.valueOf(c11);
        C35645f0.m144274n(strValueOf, "null cannot be cast to non-null type java.lang.String");
        Locale locale = Locale.ROOT;
        String upperCase = strValueOf.toUpperCase(locale);
        C35645f0.m144275o(upperCase, "toUpperCase(...)");
        if (upperCase.length() > 1) {
            if (c11 == 329) {
                return upperCase;
            }
            char cCharAt = upperCase.charAt(0);
            C35645f0.m144274n(upperCase, "null cannot be cast to non-null type java.lang.String");
            String strSubstring = upperCase.substring(1);
            C35645f0.m144275o(strSubstring, "substring(...)");
            C35645f0.m144274n(strSubstring, "null cannot be cast to non-null type java.lang.String");
            String lowerCase = strSubstring.toLowerCase(locale);
            C35645f0.m144275o(lowerCase, "toLowerCase(...)");
            return cCharAt + lowerCase;
        }
        return String.valueOf(Character.toTitleCase(c11));
    }
}
