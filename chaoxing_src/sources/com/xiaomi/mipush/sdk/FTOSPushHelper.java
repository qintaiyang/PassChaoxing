package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class FTOSPushHelper {

    /* renamed from: a */
    private static long f121764a;

    /* renamed from: a */
    private static volatile boolean f121765a;

    public static boolean getNeedRegister() {
        return f121765a;
    }

    public static void notifyFTOSNotificationClicked(Context context, Map<String, String> map) {
        PushMessageReceiver pushMessageReceiverM128411a;
        if (map == null || !map.containsKey("pushMsg")) {
            return;
        }
        String str = map.get("pushMsg");
        if (TextUtils.isEmpty(str) || (pushMessageReceiverM128411a = C31848f.m128411a(context)) == null) {
            return;
        }
        MiPushMessage miPushMessageM128410a = C31848f.m128410a(str);
        if (miPushMessageM128410a.getExtra().containsKey("notify_effect")) {
            return;
        }
        pushMessageReceiverM128411a.onNotificationMessageClicked(context, miPushMessageM128410a);
    }

    public static void setNeedRegister(boolean z11) {
        f121765a = z11;
    }

    public static void uploadToken(Context context, String str) {
        C31848f.m128418a(context, EnumC31846d.ASSEMBLE_PUSH_FTOS, str);
    }

    /* renamed from: a */
    private static void m128307a(Context context) {
        AbstractPushManager abstractPushManagerM128402a = C31847e.m128398a(context).m128402a(EnumC31846d.ASSEMBLE_PUSH_FTOS);
        if (abstractPushManagerM128402a != null) {
            AbstractC31818b.m128227a("ASSEMBLE_PUSH :  register fun touch os when network change!");
            abstractPushManagerM128402a.register();
        }
    }

    public static void doInNetworkChange(Context context) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (getNeedRegister()) {
            long j11 = f121764a;
            if (j11 <= 0 || j11 + 300000 <= jElapsedRealtime) {
                f121764a = jElapsedRealtime;
                m128307a(context);
            }
        }
    }

    public static boolean hasNetwork(Context context) {
        return C31848f.m128422a(context);
    }
}
