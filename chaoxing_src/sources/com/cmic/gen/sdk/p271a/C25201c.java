package com.cmic.gen.sdk.p271a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import com.cmic.gen.sdk.C25198a;
import com.cmic.gen.sdk.auth.C25209c;
import com.cmic.gen.sdk.p271a.C25200b;
import com.cmic.gen.sdk.p279e.C25244c;
import com.cmic.gen.sdk.p279e.C25253l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25201c implements C25200b.a {

    /* renamed from: a */
    @SuppressLint({"StaticFieldLeak"})
    private static C25201c f95686a;

    /* renamed from: b */
    private C25199a f95687b;

    /* renamed from: c */
    private C25199a f95688c;

    /* renamed from: d */
    private C25200b f95689d;

    /* renamed from: e */
    private Context f95690e;

    /* renamed from: a */
    public static C25201c m102970a(Context context) {
        if (f95686a == null) {
            synchronized (C25201c.class) {
                try {
                    if (f95686a == null) {
                        f95686a = new C25201c(context);
                    }
                } finally {
                }
            }
        }
        return f95686a;
    }

    /* renamed from: b */
    private void m102971b() {
        String strM103239b = C25253l.m103239b("sdk_config_version", "");
        if (TextUtils.isEmpty(strM103239b) || !C25209c.SDK_VERSION.equals(strM103239b)) {
            C25200b c25200bM102951a = C25200b.m102951a(true);
            this.f95689d = c25200bM102951a;
            this.f95687b = c25200bM102951a.m102962a();
            if (!TextUtils.isEmpty(strM103239b)) {
                m102972c();
            }
        } else {
            C25200b c25200bM102951a2 = C25200b.m102951a(false);
            this.f95689d = c25200bM102951a2;
            this.f95687b = c25200bM102951a2.m102965b();
        }
        this.f95689d.m102963a(this);
        this.f95688c = this.f95689d.m102962a();
    }

    /* renamed from: c */
    private void m102972c() {
        C25244c.m103188b("UmcConfigManager", "delete localConfig");
        this.f95689d.m102966c();
    }

    private C25201c(Context context) {
        this.f95690e = context;
        m102971b();
    }

    /* renamed from: a */
    public C25199a m102973a() {
        try {
            return this.f95687b.clone();
        } catch (CloneNotSupportedException unused) {
            return this.f95688c;
        }
    }

    @Override // com.cmic.gen.sdk.p271a.C25200b.a
    /* renamed from: a */
    public void mo102969a(C25199a c25199a) {
        this.f95687b = c25199a;
    }

    /* renamed from: a */
    public void m102974a(C25198a c25198a) {
        this.f95689d.m102964a(c25198a);
    }
}
