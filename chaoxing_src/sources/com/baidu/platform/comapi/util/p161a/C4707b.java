package com.baidu.platform.comapi.util.p161a;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.baidu.p168vi.VIContext;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.util.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4707b {

    /* renamed from: a */
    private String f13521a;

    /* renamed from: b */
    private String f13522b;

    /* renamed from: c */
    private String f13523c;

    /* renamed from: d */
    private String f13524d;

    /* renamed from: e */
    private String f13525e;

    /* renamed from: f */
    private String f13526f;

    /* renamed from: g */
    private String f13527g;

    /* renamed from: a */
    public void m13273a(Context context) {
        this.f13521a = context.getFilesDir().getAbsolutePath();
        String absolutePath = context.getCacheDir().getAbsolutePath();
        this.f13524d = absolutePath;
        this.f13525e = absolutePath;
        this.f13522b = Environment.getExternalStorageDirectory().getPath();
        this.f13523c = Environment.getExternalStorageDirectory().getPath();
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir != null) {
            this.f13526f = externalFilesDir.getAbsolutePath();
        }
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir != null) {
            this.f13527g = externalCacheDir.getAbsolutePath();
        }
    }

    /* renamed from: b */
    public String m13274b() {
        if (TextUtils.isEmpty(this.f13526f)) {
            m13273a(VIContext.getContext());
        }
        return this.f13526f;
    }

    /* renamed from: c */
    public String m13275c() {
        if (TextUtils.isEmpty(this.f13524d)) {
            m13273a(VIContext.getContext());
        }
        return this.f13524d;
    }

    /* renamed from: d */
    public String m13276d() {
        if (TextUtils.isEmpty(this.f13521a)) {
            m13273a(VIContext.getContext());
        }
        return this.f13521a;
    }

    /* renamed from: e */
    public String m13277e() {
        if (TextUtils.isEmpty(this.f13522b)) {
            m13273a(VIContext.getContext());
        }
        return this.f13522b;
    }

    /* renamed from: a */
    public String m13272a() {
        if (TextUtils.isEmpty(this.f13523c)) {
            m13273a(VIContext.getContext());
        }
        return this.f13523c;
    }
}
