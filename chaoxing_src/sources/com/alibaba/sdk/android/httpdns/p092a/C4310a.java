package com.alibaba.sdk.android.httpdns.p092a;

import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.HTTPDNSResult;
import com.alibaba.sdk.android.httpdns.p093b.C4311a;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4310a {

    /* renamed from: a */
    private final HTTPDNSResult f9039a;

    /* renamed from: a */
    private String f9040a;

    /* renamed from: a */
    public HTTPDNSResult m11321a() {
        return this.f9039a;
    }

    /* renamed from: a */
    public String m11322a() {
        return this.f9040a;
    }

    /* renamed from: b */
    public String[] m11327b() {
        return this.f9039a.getIpv6s();
    }

    public String toString() {
        return this.f9039a.toString();
    }

    public C4310a(String str) {
        this.f9039a = new HTTPDNSResult(str);
    }

    /* renamed from: a */
    public void m11323a(C4311a c4311a) {
        this.f9039a.update(c4311a);
        this.f9040a = c4311a.m11350e();
    }

    /* renamed from: a */
    public void m11324a(List<C4311a> list) {
        this.f9039a.update(list);
        for (C4311a c4311a : list) {
            if (c4311a.m11346c().equals(this.f9039a.getHost()) && !TextUtils.isEmpty(c4311a.m11350e())) {
                this.f9040a = c4311a.m11350e();
            }
        }
    }

    /* renamed from: a */
    public boolean m11325a() {
        return this.f9039a.isExpired();
    }

    /* renamed from: a */
    public String[] m11326a() {
        return this.f9039a.getIps();
    }
}
