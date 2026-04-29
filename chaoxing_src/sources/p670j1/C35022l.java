package p670j1;

import java.time.LocalTime;
import java.time.format.DateTimeParseException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j1.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C35022l implements InterfaceC35019i {

    /* renamed from: a */
    public static final C35022l f132486a = new C35022l();

    @Override // p670j1.InterfaceC35019i
    /* renamed from: a */
    public boolean mo139025a(String str) {
        if (str != null && !str.isEmpty()) {
            if (str.length() == 8 && str.charAt(2) == ':' && str.charAt(5) == ':') {
                char cCharAt = str.charAt(0);
                char cCharAt2 = str.charAt(1);
                char cCharAt3 = str.charAt(3);
                char cCharAt4 = str.charAt(4);
                char cCharAt5 = str.charAt(6);
                char cCharAt6 = str.charAt(7);
                return cCharAt >= '0' && cCharAt <= '2' && cCharAt2 >= '0' && cCharAt2 <= '9' && cCharAt3 >= '0' && cCharAt3 <= '6' && cCharAt4 >= '0' && cCharAt3 <= '9' && cCharAt5 >= '0' && cCharAt5 <= '6' && cCharAt6 >= '0' && cCharAt5 <= '9' && ((cCharAt - '0') * 10) + (cCharAt2 - '0') <= 24 && ((cCharAt3 - '0') * 10) + (cCharAt4 - '0') <= 60 && ((cCharAt5 - '0') * 10) + (cCharAt6 - '0') <= 61;
            }
            try {
                LocalTime.parse(str);
                return true;
            } catch (DateTimeParseException unused) {
            }
        }
        return false;
    }
}
