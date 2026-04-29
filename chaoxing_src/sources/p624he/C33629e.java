package p624he;

import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: he.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public final class C33629e {
    /* renamed from: a */
    public static boolean m135968a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return Pattern.compile("^-?\\d+$").matcher(str).matches();
    }
}
