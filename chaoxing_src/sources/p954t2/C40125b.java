package p954t2;

import java.io.File;
import p871q2.C39171a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t2.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40125b {
    /* renamed from: a */
    public static String m163116a(String str) {
        String strM163122a;
        try {
            strM163122a = C40129f.m163122a(str);
        } catch (Throwable unused) {
            strM163122a = "";
        }
        if (C39171a.m159571d(strM163122a)) {
            return C40126c.m163117a(".SystemConfig" + File.separator + str);
        }
        return strM163122a;
    }
}
