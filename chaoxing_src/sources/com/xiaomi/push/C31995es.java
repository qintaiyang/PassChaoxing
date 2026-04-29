package com.xiaomi.push;

import android.util.Log;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31998ev;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.es */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C31995es {

    /* renamed from: a */
    private static final boolean f122639a = Log.isLoggable("BCompressed", 3);

    /* renamed from: a */
    public static byte[] m129593a(C31994er c31994er, byte[] bArr) {
        try {
            byte[] bArrM129611a = C31998ev.a.m129611a(bArr);
            if (f122639a) {
                AbstractC31818b.m128228a("BCompressed", "decompress " + bArr.length + " to " + bArrM129611a.length + " for " + c31994er);
                if (c31994er.f122633a == 1) {
                    AbstractC31818b.m128228a("BCompressed", "decompress not support upStream");
                    return bArrM129611a;
                }
            }
            return bArrM129611a;
        } catch (Exception e11) {
            AbstractC31818b.m128228a("BCompressed", "decompress error " + e11);
            return bArr;
        }
    }
}
