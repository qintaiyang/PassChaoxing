package com.umeng.crash;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.crash.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C30973c {

    /* renamed from: r */
    private static final C30973c f119507r = new C30973c();

    /* renamed from: a */
    Application f119508a;

    /* renamed from: b */
    String f119509b;

    /* renamed from: c */
    String f119510c;

    /* renamed from: d */
    String f119511d;

    /* renamed from: e */
    String f119512e;

    /* renamed from: f */
    String f119513f;

    /* renamed from: g */
    String f119514g;

    /* renamed from: h */
    String f119515h;

    /* renamed from: i */
    String f119516i;

    /* renamed from: j */
    String f119517j;

    /* renamed from: k */
    long f119518k;

    /* renamed from: o */
    int f119522o;

    /* renamed from: p */
    int f119523p;

    /* renamed from: l */
    int f119519l = 300;

    /* renamed from: m */
    int f119520m = 100;

    /* renamed from: n */
    int f119521n = 100;

    /* renamed from: q */
    final Map<String, String> f119524q = new LinkedHashMap();

    /* renamed from: a */
    public static void m126520a(final Context context) {
        final C30973c c30973c = f119507r;
        c30973c.f119518k = System.currentTimeMillis();
        String packageName = context.getPackageName();
        if (TextUtils.isEmpty(packageName)) {
            packageName = "unknown";
        }
        c30973c.f119508a = (Application) context;
        c30973c.f119512e = packageName;
        c30973c.f119509b = C30983m.m126570c(context);
        c30973c.f119514g = C30983m.m126572d(context);
        c30973c.f119515h = C30983m.m126575e(context);
        c30973c.f119513f = C30983m.m126560a(context);
        c30973c.f119516i = C30983m.m126567b(context);
        c30973c.f119517j = context.getApplicationInfo().nativeLibraryDir;
        c30973c.f119510c = C30981k.m126541a(context).getPath();
        C30972b.m126517a(new Runnable() { // from class: com.umeng.crash.c.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public final void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                String strM126536a = C30980j.m126536a(context, c30973c.f119513f);
                if (!TextUtils.equals(strM126536a, c30973c.f119514g)) {
                    Context context2 = context;
                    C30973c c30973c2 = c30973c;
                    String str = c30973c2.f119513f;
                    String str2 = c30973c2.f119514g;
                    try {
                        SharedPreferences sharedPreferences = context2.getSharedPreferences("um_crash_cfg", 0);
                        String str3 = "k_ver";
                        if (!TextUtils.isEmpty(str)) {
                            String[] strArrSplit = str.split(Constants.COLON_SEPARATOR);
                            if (strArrSplit.length > 1) {
                                str3 = "k_ver_" + strArrSplit[1];
                            }
                        }
                        sharedPreferences.edit().putString(str3, str2).apply();
                    } catch (Exception e11) {
                        UCrash.m126512a().mo126527a("UCrash", "save app ver failed", e11);
                    }
                }
                c30973c.f119511d = strM126536a;
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* renamed from: b */
    public final Map<String, String> m126521b() {
        LinkedHashMap linkedHashMap;
        synchronized (this.f119524q) {
            linkedHashMap = new LinkedHashMap(this.f119524q);
        }
        return linkedHashMap;
    }

    private C30973c() {
    }

    /* renamed from: a */
    public static C30973c m126519a() {
        return f119507r;
    }
}
