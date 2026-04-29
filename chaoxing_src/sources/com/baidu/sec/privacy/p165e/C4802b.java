package com.baidu.sec.privacy.p165e;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.baidu.sec.privacy.p167f.C4807c;
import com.baidu.sec.privacy.p167f.C4809e;
import com.bumptech.glide.manager.C5026f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.sec.privacy.e.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4802b {

    /* renamed from: a */
    public static volatile C4802b f13664a;

    /* renamed from: b */
    public static Context f13665b;

    /* renamed from: a */
    public static C4802b m13567a(Context context) {
        if (f13664a == null) {
            synchronized (C4802b.class) {
                f13664a = new C4802b(context);
            }
        }
        return f13664a;
    }

    public C4802b(Context context) {
        f13665b = context;
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: a */
    public NetworkInfo m13568a() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) f13665b.getSystemService("connectivity");
            if (C4809e.m13628a(f13665b, new String[]{C5026f.f14646b})) {
                return connectivityManager.getActiveNetworkInfo();
            }
            return null;
        } catch (Throwable th) {
            C4807c.m13589a(th);
            return null;
        }
    }
}
