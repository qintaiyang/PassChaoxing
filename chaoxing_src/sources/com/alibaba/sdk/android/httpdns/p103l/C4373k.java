package com.alibaba.sdk.android.httpdns.p103l;

import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.p097f.C4326b;
import com.alibaba.sdk.android.httpdns.p097f.C4332h;
import com.alibaba.sdk.android.httpdns.p102k.C4351b;
import com.alibaba.sdk.android.httpdns.p102k.C4353d;
import com.alibaba.sdk.android.httpdns.p102k.C4354e;
import com.alibaba.sdk.android.httpdns.p102k.C4355f;
import com.alibaba.sdk.android.httpdns.p102k.C4356g;
import com.alibaba.sdk.android.httpdns.p102k.C4360k;
import com.alibaba.sdk.android.httpdns.p102k.InterfaceC4358i;
import com.alibaba.sdk.android.httpdns.p104m.C4385d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.l.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4373k {

    /* renamed from: a */
    private final C4326b f9295a;

    /* renamed from: a */
    private final C4332h f9296a;

    /* renamed from: a */
    private final C4366d f9297a;

    /* renamed from: a */
    private final C4385d f9298a;

    /* renamed from: a */
    private final HashMap<String, String> f9299a = new HashMap<>();

    /* renamed from: a */
    public void m11615a() {
        this.f9297a.m11587c();
    }

    /* renamed from: a */
    public void m11616a(String str, RequestIpType requestIpType, Map<String, String> map, String str2, InterfaceC4358i<C4374l> interfaceC4358i) {
        C4354e c4354eM11605a = C4372j.m11605a(this.f9295a, str, requestIpType, map, str2, this.f9299a, this.f9296a);
        c4354eM11605a.m11564b(str);
        c4354eM11605a.m11558a(requestIpType);
        if (HttpDnsLog.m11666a()) {
            HttpDnsLog.m11663a("start resolve ip request for " + str + " " + requestIpType);
        }
        this.f9297a.m11584a().mo11591a(this.f9295a, c4354eM11605a, interfaceC4358i);
    }

    public C4373k(C4326b c4326b, C4385d c4385d, C4332h c4332h) {
        this.f9295a = c4326b;
        this.f9298a = c4385d;
        this.f9297a = new C4366d(c4326b, c4385d);
        this.f9296a = c4332h;
    }

    /* renamed from: a */
    public void m11617a(ArrayList<String> arrayList, RequestIpType requestIpType, InterfaceC4358i<C4363a> interfaceC4358i) {
        C4354e c4354eM11606a = C4372j.m11606a(this.f9295a, arrayList, requestIpType, this.f9296a);
        c4354eM11606a.m11558a(requestIpType);
        if (HttpDnsLog.m11666a()) {
            HttpDnsLog.m11663a("start resolve hosts async for " + arrayList.toString() + " " + requestIpType);
        }
        try {
            this.f9295a.m11432b().execute(new C4355f(new C4360k(new C4356g(new C4356g(new C4353d(c4354eM11606a, new C4364b()), new C4351b(this.f9295a.m11418a())), new C4378p(this.f9295a, this.f9298a, this.f9297a)), 1), interfaceC4358i));
        } catch (Throwable th2) {
            interfaceC4358i.mo11502a(th2);
        }
    }

    /* renamed from: a */
    public void m11618a(Map<String, String> map) {
        this.f9299a.clear();
        if (map != null) {
            this.f9299a.putAll(map);
        }
    }
}
