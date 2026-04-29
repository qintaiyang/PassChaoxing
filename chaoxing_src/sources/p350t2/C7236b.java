package p350t2;

import java.io.File;
import p319q2.C6671a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t2.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7236b {
    /* renamed from: a */
    public static String m24219a(String str) {
        String strM24225a;
        try {
            strM24225a = C7240f.m24225a(str);
        } catch (Throwable unused) {
            strM24225a = "";
        }
        if (C6671a.m22033d(strM24225a)) {
            return C7237c.m24220a(".SystemConfig" + File.separator + str);
        }
        return strM24225a;
    }
}
