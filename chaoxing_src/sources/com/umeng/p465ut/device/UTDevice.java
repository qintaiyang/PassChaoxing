package com.umeng.p465ut.device;

import android.content.Context;
import com.umeng.p465ut.p470b.p473b.C31518c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UTDevice {
    private static String getTid(Context context) {
        return C31518c.getTid(context);
    }

    public static String getUtdid(Context context) {
        return C31518c.getUtdid(context);
    }

    private static boolean isNewDid(Context context) {
        return C31518c.isNewDid(context);
    }

    private static void removeTid(Context context) {
        C31518c.removeTid(context);
    }

    private static void resetDid(Context context, String str, long j11) {
        C31518c.resetDid(context, str, j11);
    }
}
