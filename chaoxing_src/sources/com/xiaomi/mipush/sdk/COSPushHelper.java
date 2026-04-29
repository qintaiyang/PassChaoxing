package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class COSPushHelper {

    /* renamed from: a */
    private static long f121762a;

    /* renamed from: a */
    private static volatile boolean f121763a;

    public static boolean getNeedRegister() {
        return f121763a;
    }

    public static synchronized void setNeedRegister(boolean z11) {
        f121763a = z11;
    }

    public static void uploadToken(Context context, String str) {
        C31848f.m128418a(context, EnumC31846d.ASSEMBLE_PUSH_COS, str);
    }

    public static void convertMessage(Intent intent) {
        C31848f.m128420a(intent);
    }

    public static void doInNetworkChange(Context context) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (getNeedRegister()) {
            long j11 = f121762a;
            if (j11 <= 0 || j11 + 300000 <= jElapsedRealtime) {
                f121762a = jElapsedRealtime;
                registerCOSAssemblePush(context);
            }
        }
    }

    public static boolean hasNetwork(Context context) {
        return C31848f.m128422a(context);
    }

    public static void registerCOSAssemblePush(Context context) {
        AbstractPushManager abstractPushManagerM128402a = C31847e.m128398a(context).m128402a(EnumC31846d.ASSEMBLE_PUSH_COS);
        if (abstractPushManagerM128402a != null) {
            AbstractC31818b.m128227a("ASSEMBLE_PUSH :  register cos when network change!");
            abstractPushManagerM128402a.register();
        }
    }

    public static void onNotificationMessageCome(Context context, String str) {
    }

    public static void onPassThoughMessageCome(Context context, String str) {
    }
}
