package com.baidu.mapsdkplatform.comapi.util;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import com.baidu.mapsdkplatform.comapi.Initializer;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.util.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5019d {

    /* renamed from: a */
    private final boolean f14220a;

    /* renamed from: b */
    private final String f14221b;

    /* renamed from: c */
    private final String f14222c;

    /* renamed from: d */
    private final String f14223d;

    /* renamed from: e */
    private final String f14224e;

    /* renamed from: f */
    private final String f14225f;

    /* renamed from: a */
    public String m15193a() {
        return this.f14221b + File.separator + "BaiduMapSDKNew";
    }

    /* renamed from: b */
    public String m15194b() {
        return this.f14223d;
    }

    /* renamed from: c */
    public String m15195c() {
        return this.f14221b;
    }

    /* renamed from: d */
    public String m15196d() {
        return this.f14224e;
    }

    public boolean equals(Object obj) {
        if (obj == null || !C5019d.class.isInstance(obj)) {
            return false;
        }
        return this.f14221b.equals(((C5019d) obj).f14221b);
    }

    public C5019d(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir != null && externalFilesDir.exists()) {
                this.f14221b = externalFilesDir.getPath();
            } else {
                this.f14221b = context.getFilesDir().getPath();
            }
        } else if (Initializer.isAgreePrivacyMode()) {
            this.f14221b = Environment.getExternalStorageDirectory().getAbsolutePath();
        } else {
            this.f14221b = context.getFilesDir().getAbsolutePath();
        }
        this.f14220a = false;
        this.f14222c = this.f14221b + File.separator + "BaiduMapSDKNew";
        this.f14223d = context.getCacheDir().getAbsolutePath();
        this.f14224e = "";
        this.f14225f = "";
    }
}
