package com.huawei.hms.framework.network.grs.p314h;

import com.huawei.hms.framework.common.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.framework.network.grs.h.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27394e {

    /* renamed from: a */
    private static final String f103164a = "e";

    /* renamed from: a */
    public static boolean m110073a(Long l11) {
        if (l11 == null) {
            Logger.m109880v(f103164a, "Method isTimeExpire input param expireTime is null.");
            return true;
        }
        try {
        } catch (NumberFormatException unused) {
            Logger.m109880v(f103164a, "isSpExpire spValue NumberFormatException.");
        }
        if (l11.longValue() - System.currentTimeMillis() >= 0) {
            Logger.m109878i(f103164a, "isSpExpire false.");
            return false;
        }
        Logger.m109878i(f103164a, "isSpExpire true.");
        return true;
    }

    /* renamed from: a */
    public static boolean m110074a(Long l11, long j11) {
        if (l11 == null) {
            Logger.m109880v(f103164a, "Method isTimeWillExpire input param expireTime is null.");
            return true;
        }
        try {
            if (l11.longValue() - (System.currentTimeMillis() + j11) >= 0) {
                Logger.m109880v(f103164a, "isSpExpire false.");
                return false;
            }
        } catch (NumberFormatException unused) {
            Logger.m109880v(f103164a, "isSpExpire spValue NumberFormatException.");
        }
        return true;
    }
}
