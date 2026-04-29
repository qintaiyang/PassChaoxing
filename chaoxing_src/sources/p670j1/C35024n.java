package p670j1;

import com.alibaba.fastjson2.util.C4273t0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j1.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C35024n implements InterfaceC35019i {

    /* renamed from: a */
    public static final C35024n f132488a = new C35024n();

    @Override // p670j1.InterfaceC35019i
    /* renamed from: a */
    public boolean mo139025a(String str) {
        if (str == null) {
            return false;
        }
        if (str.length() == 32) {
            return (C4273t0.m11237a(str, 28) | (((((C4273t0.m11237a(str, 8) | (C4273t0.m11237a(str, 0) | C4273t0.m11237a(str, 4))) | C4273t0.m11237a(str, 12)) | C4273t0.m11237a(str, 16)) | C4273t0.m11237a(str, 20)) | C4273t0.m11237a(str, 24))) >= 0;
        }
        if (str.length() == 36) {
            char cCharAt = str.charAt(8);
            char cCharAt2 = str.charAt(13);
            char cCharAt3 = str.charAt(18);
            char cCharAt4 = str.charAt(23);
            if (cCharAt == '-' && cCharAt2 == '-' && cCharAt3 == '-' && cCharAt4 == '-') {
                long jM11237a = C4273t0.m11237a(str, 0);
                long jM11237a2 = C4273t0.m11237a(str, 4);
                long jM11237a3 = C4273t0.m11237a(str, 9);
                long jM11237a4 = C4273t0.m11237a(str, 14);
                long jM11237a5 = C4273t0.m11237a(str, 19);
                if ((C4273t0.m11237a(str, 28) | jM11237a2 | jM11237a | jM11237a3 | jM11237a4 | jM11237a5 | C4273t0.m11237a(str, 24) | C4273t0.m11237a(str, 32)) >= 0) {
                    return true;
                }
            }
        }
        return false;
    }
}
