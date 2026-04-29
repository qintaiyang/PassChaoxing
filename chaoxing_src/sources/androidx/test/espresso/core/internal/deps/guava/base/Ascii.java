package androidx.test.espresso.core.internal.deps.guava.base;

import io.noties.markwon.ext.latex.C34207e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class Ascii {
    public static boolean isUpperCase(char c11) {
        return c11 >= 'A' && c11 <= 'Z';
    }

    public static String toLowerCase(String str) {
        int length = str.length();
        int i11 = 0;
        while (i11 < length) {
            if (isUpperCase(str.charAt(i11))) {
                char[] charArray = str.toCharArray();
                while (i11 < length) {
                    char c11 = charArray[i11];
                    if (isUpperCase(c11)) {
                        charArray[i11] = (char) (c11 ^ C34207e.f129636e);
                    }
                    i11++;
                }
                return String.valueOf(charArray);
            }
            i11++;
        }
        return str;
    }
}
