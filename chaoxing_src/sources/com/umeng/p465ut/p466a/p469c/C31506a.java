package com.umeng.p465ut.p466a.p469c;

import android.content.Context;
import com.umeng.commonsdk.utils.UMUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.ut.a.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31506a {
    /* renamed from: a */
    public static boolean m127251a(Context context) {
        try {
            return UMUtils.isMainProgress(context);
        } catch (Throwable th2) {
            th2.printStackTrace();
            return true;
        }
    }
}
