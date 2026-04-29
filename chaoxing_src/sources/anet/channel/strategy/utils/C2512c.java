package anet.channel.strategy.utils;

import android.content.Context;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.util.ALog;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.strategy.utils.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2512c {
    /* renamed from: a */
    public static String m1707a(String str, String str2) {
        String str3;
        String str4;
        try {
            Context context = GlobalAppRuntimeInfo.getContext();
            Class<?> cls = Class.forName("com.alibaba.sdk.android.httpdns.HttpDns");
            Object objInvoke = cls.getMethod("getService", Context.class, String.class).invoke(null, context, str);
            Class<?> cls2 = Boolean.TYPE;
            Method method = cls.getMethod("setExpiredIPEnabled", cls2);
            Boolean bool = Boolean.TRUE;
            method.invoke(objInvoke, bool);
            cls.getMethod("setHTTPSRequestEnabled", cls2).invoke(objInvoke, bool);
            Method method2 = cls.getMethod("getIpByHostAsync", String.class);
            str3 = null;
            int i9 = 0;
            while (true) {
                try {
                    str4 = (String) method2.invoke(objInvoke, str2);
                    if (str4 != null) {
                        break;
                    }
                    try {
                        Thread.sleep(100L);
                        i9++;
                        if (i9 >= 5) {
                            break;
                        }
                        str3 = str4;
                    } catch (Throwable th) {
                        th = th;
                        str3 = str4;
                        try {
                            ALog.m1719i("awcn.LocalDnsStrategy", "httpDns", null, str2, th.getMessage());
                            ALog.m1719i("awcn.LocalDnsStrategy", "httpDns", null, str2, str3);
                            return str3;
                        } catch (Throwable th2) {
                            ALog.m1719i("awcn.LocalDnsStrategy", "httpDns", null, str2, str3);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            ALog.m1719i("awcn.LocalDnsStrategy", "httpDns", null, str2, str4);
            return str4;
        } catch (Throwable th4) {
            th = th4;
            str3 = null;
        }
    }
}
