package com.baidu.mapsdkplatform.comapi.util;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import com.baidu.mapsdkplatform.comapi.Initializer;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.util.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4493d {

    /* renamed from: a */
    private final boolean f12493a;

    /* renamed from: b */
    private final String f12494b;

    /* renamed from: c */
    private final String f12495c;

    /* renamed from: d */
    private final String f12496d;

    /* renamed from: e */
    private final String f12497e;

    /* renamed from: f */
    private final String f12498f;

    /* renamed from: a */
    public String m11912a() {
        return this.f12494b + File.separator + "BaiduMapSDKNew";
    }

    /* renamed from: b */
    public String m11913b() {
        return this.f12496d;
    }

    /* renamed from: c */
    public String m11914c() {
        return this.f12494b;
    }

    /* renamed from: d */
    public String m11915d() {
        return this.f12497e;
    }

    public boolean equals(Object obj) {
        if (obj == null || !C4493d.class.isInstance(obj)) {
            return false;
        }
        return this.f12494b.equals(((C4493d) obj).f12494b);
    }

    public C4493d(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir != null && externalFilesDir.exists()) {
                this.f12494b = externalFilesDir.getPath();
            } else {
                this.f12494b = context.getFilesDir().getPath();
            }
        } else if (Initializer.isAgreePrivacyMode()) {
            this.f12494b = Environment.getExternalStorageDirectory().getAbsolutePath();
        } else {
            this.f12494b = context.getFilesDir().getAbsolutePath();
        }
        this.f12493a = false;
        this.f12495c = this.f12494b + File.separator + "BaiduMapSDKNew";
        this.f12496d = context.getCacheDir().getAbsolutePath();
        this.f12497e = "";
        this.f12498f = "";
    }
}
