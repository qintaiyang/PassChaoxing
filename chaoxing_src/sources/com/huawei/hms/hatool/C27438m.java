package com.huawei.hms.hatool;

import android.content.Context;
import com.heytap.mcssdk.constant.C27108b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27438m {

    /* renamed from: b */
    private static C27438m f103293b;

    /* renamed from: c */
    private static final Object f103294c = new Object();

    /* renamed from: a */
    private Context f103295a;

    /* renamed from: a */
    public static C27438m m110315a() {
        if (f103293b == null) {
            m110316b();
        }
        return f103293b;
    }

    /* renamed from: b */
    private static synchronized void m110316b() {
        if (f103293b == null) {
            f103293b = new C27438m();
        }
    }

    /* renamed from: a */
    public void m110317a(Context context) {
        synchronized (f103294c) {
            try {
                if (this.f103295a != null) {
                    C27460v.m110479f("hmsSdk", "DataManager already initialized.");
                    return;
                }
                this.f103295a = context;
                C27454s.m110415c().m110420b().m110205a(this.f103295a);
                C27454s.m110415c().m110420b().m110224j(context.getPackageName());
                C27429j.m110258a().m110261a(context);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private C27438m() {
    }

    /* renamed from: a */
    public void m110318a(String str) {
        C27460v.m110474c("hmsSdk", "HiAnalyticsDataManager.setAppid(String appid) is execute.");
        Context context = this.f103295a;
        if (context == null) {
            C27460v.m110478e("hmsSdk", "sdk is not init");
        } else {
            C27454s.m110415c().m110420b().m110222i(C27416e1.m110185a(C27108b.f102114u, str, "[a-zA-Z0-9_][a-zA-Z0-9. _-]{0,255}", context.getPackageName()));
        }
    }
}
