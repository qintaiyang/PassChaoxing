package com.alibaba.sdk.android.httpdns.p059a;

import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.HTTPDNSResult;
import com.alibaba.sdk.android.httpdns.p060b.C3785a;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3784a {

    /* renamed from: a */
    private final HTTPDNSResult f7312a;

    /* renamed from: a */
    private String f7313a;

    /* renamed from: a */
    public HTTPDNSResult m8039a() {
        return this.f7312a;
    }

    /* renamed from: a */
    public String m8040a() {
        return this.f7313a;
    }

    /* renamed from: b */
    public String[] m8045b() {
        return this.f7312a.getIpv6s();
    }

    public String toString() {
        return this.f7312a.toString();
    }

    public C3784a(String str) {
        this.f7312a = new HTTPDNSResult(str);
    }

    /* renamed from: a */
    public void m8041a(C3785a c3785a) {
        this.f7312a.update(c3785a);
        this.f7313a = c3785a.m8068e();
    }

    /* renamed from: a */
    public void m8042a(List<C3785a> list) {
        this.f7312a.update(list);
        for (C3785a c3785a : list) {
            if (c3785a.m8064c().equals(this.f7312a.getHost()) && !TextUtils.isEmpty(c3785a.m8068e())) {
                this.f7313a = c3785a.m8068e();
            }
        }
    }

    /* renamed from: a */
    public boolean m8043a() {
        return this.f7312a.isExpired();
    }

    /* renamed from: a */
    public String[] m8044a() {
        return this.f7312a.getIps();
    }
}
