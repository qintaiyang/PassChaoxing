package p243j1;

import com.alibaba.fastjson2.util.C3747t0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j1.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C6064n implements InterfaceC6059i {

    /* renamed from: a */
    public static final C6064n f18798a = new C6064n();

    @Override // p243j1.InterfaceC6059i
    /* renamed from: a */
    public boolean mo20374a(String str) {
        if (str == null) {
            return false;
        }
        if (str.length() == 32) {
            return (C3747t0.m7955a(str, 28) | (((((C3747t0.m7955a(str, 8) | (C3747t0.m7955a(str, 0) | C3747t0.m7955a(str, 4))) | C3747t0.m7955a(str, 12)) | C3747t0.m7955a(str, 16)) | C3747t0.m7955a(str, 20)) | C3747t0.m7955a(str, 24))) >= 0;
        }
        if (str.length() == 36) {
            char cCharAt = str.charAt(8);
            char cCharAt2 = str.charAt(13);
            char cCharAt3 = str.charAt(18);
            char cCharAt4 = str.charAt(23);
            if (cCharAt == '-' && cCharAt2 == '-' && cCharAt3 == '-' && cCharAt4 == '-') {
                long jM7955a = C3747t0.m7955a(str, 0);
                long jM7955a2 = C3747t0.m7955a(str, 4);
                long jM7955a3 = C3747t0.m7955a(str, 9);
                long jM7955a4 = C3747t0.m7955a(str, 14);
                long jM7955a5 = C3747t0.m7955a(str, 19);
                if ((C3747t0.m7955a(str, 28) | jM7955a2 | jM7955a | jM7955a3 | jM7955a4 | jM7955a5 | C3747t0.m7955a(str, 24) | C3747t0.m7955a(str, 32)) >= 0) {
                    return true;
                }
            }
        }
        return false;
    }
}
