package com.baidu.sec.privacy.p198e;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.baidu.sec.privacy.p200f.C5333c;
import com.baidu.sec.privacy.p200f.C5335e;
import com.bumptech.glide.manager.C5552f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.sec.privacy.e.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5328b {

    /* renamed from: a */
    public static volatile C5328b f15391a;

    /* renamed from: b */
    public static Context f15392b;

    /* renamed from: a */
    public static C5328b m16848a(Context context) {
        if (f15391a == null) {
            synchronized (C5328b.class) {
                f15391a = new C5328b(context);
            }
        }
        return f15391a;
    }

    public C5328b(Context context) {
        f15392b = context;
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: a */
    public NetworkInfo m16849a() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) f15392b.getSystemService("connectivity");
            if (C5335e.m16909a(f15392b, new String[]{C5552f.f16373b})) {
                return connectivityManager.getActiveNetworkInfo();
            }
            return null;
        } catch (Throwable th2) {
            C5333c.m16870a(th2);
            return null;
        }
    }
}
