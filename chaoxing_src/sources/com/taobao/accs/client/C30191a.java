package com.taobao.accs.client;

import android.app.ActivityManager;
import android.content.Context;
import android.text.TextUtils;
import com.taobao.accs.IProcessName;
import com.taobao.accs.utl.ALog;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.client.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30191a {

    /* renamed from: a */
    public static String f114821a;

    /* renamed from: b */
    public static String f114822b;

    /* renamed from: c */
    public static String f114823c;

    /* renamed from: d */
    public static String f114824d;

    /* renamed from: e */
    public static IProcessName f114825e;

    /* renamed from: f */
    public static AtomicInteger f114826f = new AtomicInteger(-1);

    /* renamed from: g */
    private static volatile C30191a f114827g;

    /* renamed from: h */
    private static Context f114828h;

    /* renamed from: i */
    private ActivityManager f114829i;

    /* renamed from: a */
    public static C30191a m122261a(Context context) {
        if (f114827g == null) {
            synchronized (C30191a.class) {
                try {
                    if (f114827g == null) {
                        f114827g = new C30191a(context);
                    }
                } finally {
                }
            }
        }
        return f114827g;
    }

    /* renamed from: b */
    public static String m122262b() {
        String str = TextUtils.isEmpty(f114821a) ? "com.umeng.message.component.UmengIntentService" : f114821a;
        ALog.m122465d("AdapterGlobalClientInfo", "getAgooCustomServiceName", "serviceName", str);
        return str;
    }

    /* renamed from: c */
    public static boolean m122263c() {
        return f114826f.intValue() == 0;
    }

    private C30191a(Context context) {
        if (context != null) {
            if (f114828h == null) {
                f114828h = context.getApplicationContext();
                return;
            }
            return;
        }
        throw new RuntimeException("Context is null!!");
    }

    /* renamed from: a */
    public ActivityManager m122264a() {
        if (this.f114829i == null) {
            this.f114829i = (ActivityManager) f114828h.getSystemService("activity");
        }
        return this.f114829i;
    }
}
