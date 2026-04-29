package com.umeng.p465ut.p470b.p473b;

import android.content.Context;
import com.umeng.p465ut.p466a.C31496a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.ut.b.b.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31518c {
    public static String getTid(Context context) {
        if (context == null) {
            return null;
        }
        return C31519d.m127289a(context).m127305m();
    }

    public static String getUtdid(Context context) {
        if (context == null) {
            return "ffffffffffffffffffffffff";
        }
        C31496a.m127236a().m127241a(context);
        return C31516a.m127282a().getUtdid(context);
    }

    public static boolean isNewDid(Context context) {
        if (context == null) {
            return false;
        }
        return C31519d.m127289a(context).m127303d();
    }

    public static void removeTid(Context context) {
        if (context == null) {
            return;
        }
        C31519d.m127289a(context).m127304f();
    }

    public static void resetDid(Context context, String str, long j11) {
        if (context == null) {
            return;
        }
        C31519d.m127289a(context).m127301a(str, j11);
    }
}
