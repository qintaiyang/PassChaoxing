package com.huawei.hms.framework.network.grs.p311g;

import android.content.Context;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.p309e.C27371c;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.framework.network.grs.g.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27377a {

    /* renamed from: a */
    protected C27380d f103091a;

    /* renamed from: b */
    private final String f103092b;

    /* renamed from: c */
    private final C27379c f103093c;

    /* renamed from: d */
    private final int f103094d;

    /* renamed from: e */
    private final Context f103095e;

    /* renamed from: f */
    private final String f103096f;

    /* renamed from: g */
    private final GrsBaseInfo f103097g;

    /* renamed from: h */
    private final C27371c f103098h;

    /* renamed from: a */
    public Context m109980a() {
        return this.f103095e;
    }

    /* renamed from: b */
    public C27379c m109981b() {
        return this.f103093c;
    }

    /* renamed from: c */
    public String m109982c() {
        return this.f103092b;
    }

    /* renamed from: d */
    public int m109983d() {
        return this.f103094d;
    }

    /* renamed from: e */
    public String m109984e() {
        return this.f103096f;
    }

    /* renamed from: f */
    public C27371c m109985f() {
        return this.f103098h;
    }

    /* renamed from: g */
    public Callable<C27380d> m109986g() {
        return new CallableC27382f(this.f103092b, this.f103094d, this.f103093c, this.f103095e, this.f103096f, this.f103097g, this.f103098h);
    }

    public C27377a(String str, int i11, C27379c c27379c, Context context, String str2, GrsBaseInfo grsBaseInfo, C27371c c27371c) {
        this.f103092b = str;
        this.f103093c = c27379c;
        this.f103094d = i11;
        this.f103095e = context;
        this.f103096f = str2;
        this.f103097g = grsBaseInfo;
        this.f103098h = c27371c;
    }
}
