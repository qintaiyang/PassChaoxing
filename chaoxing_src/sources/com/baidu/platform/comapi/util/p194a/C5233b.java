package com.baidu.platform.comapi.util.p194a;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.baidu.p201vi.VIContext;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.util.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5233b {

    /* renamed from: a */
    private String f15248a;

    /* renamed from: b */
    private String f15249b;

    /* renamed from: c */
    private String f15250c;

    /* renamed from: d */
    private String f15251d;

    /* renamed from: e */
    private String f15252e;

    /* renamed from: f */
    private String f15253f;

    /* renamed from: g */
    private String f15254g;

    /* renamed from: a */
    public void m16554a(Context context) {
        this.f15248a = context.getFilesDir().getAbsolutePath();
        String absolutePath = context.getCacheDir().getAbsolutePath();
        this.f15251d = absolutePath;
        this.f15252e = absolutePath;
        this.f15249b = Environment.getExternalStorageDirectory().getPath();
        this.f15250c = Environment.getExternalStorageDirectory().getPath();
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir != null) {
            this.f15253f = externalFilesDir.getAbsolutePath();
        }
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir != null) {
            this.f15254g = externalCacheDir.getAbsolutePath();
        }
    }

    /* renamed from: b */
    public String m16555b() {
        if (TextUtils.isEmpty(this.f15253f)) {
            m16554a(VIContext.getContext());
        }
        return this.f15253f;
    }

    /* renamed from: c */
    public String m16556c() {
        if (TextUtils.isEmpty(this.f15251d)) {
            m16554a(VIContext.getContext());
        }
        return this.f15251d;
    }

    /* renamed from: d */
    public String m16557d() {
        if (TextUtils.isEmpty(this.f15248a)) {
            m16554a(VIContext.getContext());
        }
        return this.f15248a;
    }

    /* renamed from: e */
    public String m16558e() {
        if (TextUtils.isEmpty(this.f15249b)) {
            m16554a(VIContext.getContext());
        }
        return this.f15249b;
    }

    /* renamed from: a */
    public String m16553a() {
        if (TextUtils.isEmpty(this.f15250c)) {
            m16554a(VIContext.getContext());
        }
        return this.f15250c;
    }
}
