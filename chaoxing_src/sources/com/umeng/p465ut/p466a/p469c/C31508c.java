package com.umeng.p465ut.p466a.p469c;

import android.content.Context;
import com.umeng.commonsdk.framework.UMFrUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.ut.a.c.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31508c {
    /* renamed from: b */
    public static boolean m127257b(Context context) {
        if (context == null) {
            return true;
        }
        try {
            return UMFrUtils.isOnline(context);
        } catch (Throwable th2) {
            C31510e.m127264a("", th2, new Object[0]);
            return true;
        }
    }
}
