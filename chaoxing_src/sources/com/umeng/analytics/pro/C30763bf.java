package com.umeng.analytics.pro;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMRTLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.bf */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30763bf {

    /* renamed from: a */
    private static InterfaceC30762be f117889a;

    /* renamed from: b */
    private static String f117890b;

    /* renamed from: c */
    private static boolean f117891c;

    /* renamed from: a */
    public static synchronized String m125250a(Context context) {
        if (!UMConfigure.shouldCollectOaid()) {
            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>>*** OpenDeviceId.getOAID(): oaid开关已关闭。");
            return null;
        }
        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>>*** real call OpenDeviceId.getOaid()");
        if (context == null) {
            return null;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return null;
        }
        if (f117889a == null) {
            f117889a = C30765bh.m125262a();
        }
        InterfaceC30762be interfaceC30762be = f117889a;
        if (interfaceC30762be != null) {
            try {
                String strMo125249a = interfaceC30762be.mo125249a(context);
                if (!TextUtils.isEmpty(strMo125249a)) {
                    f117890b = strMo125249a;
                }
                f117891c = true;
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "OpenDeviceId:getOAID() result: " + f117890b);
                return f117890b;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    @Deprecated
    /* renamed from: c */
    public static synchronized String m125252c(Context context) {
        if (UMConfigure.shouldCollectOaid()) {
            return null;
        }
        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>>*** OpenDeviceId.getHonorCompatibleOaid(): oaid开关已关闭。");
        return null;
    }

    @Deprecated
    /* renamed from: d */
    public static synchronized String m125253d(Context context) {
        if (UMConfigure.shouldCollectOaid()) {
            return null;
        }
        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>>*** OpenDeviceId.getHonorCompatibleOaidFromCache(): oaid开关已关闭。");
        return null;
    }

    /* renamed from: b */
    public static String m125251b(Context context) {
        if (!UMConfigure.shouldCollectOaid()) {
            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>>*** OpenDeviceId.getOAIDFromCache(): oaid开关已关闭。");
            return null;
        }
        if (f117891c) {
            return f117890b;
        }
        return m125250a(context);
    }
}
