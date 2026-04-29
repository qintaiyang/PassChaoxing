package com.alibaba.sdk.android.httpdns.p070l;

import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.p064f.C3800b;
import com.alibaba.sdk.android.httpdns.p064f.C3806h;
import com.alibaba.sdk.android.httpdns.p069k.C3825b;
import com.alibaba.sdk.android.httpdns.p069k.C3827d;
import com.alibaba.sdk.android.httpdns.p069k.C3828e;
import com.alibaba.sdk.android.httpdns.p069k.C3829f;
import com.alibaba.sdk.android.httpdns.p069k.C3830g;
import com.alibaba.sdk.android.httpdns.p069k.C3834k;
import com.alibaba.sdk.android.httpdns.p069k.InterfaceC3832i;
import com.alibaba.sdk.android.httpdns.p071m.C3859d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.l.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3847k {

    /* renamed from: a */
    private final C3800b f7568a;

    /* renamed from: a */
    private final C3806h f7569a;

    /* renamed from: a */
    private final C3840d f7570a;

    /* renamed from: a */
    private final C3859d f7571a;

    /* renamed from: a */
    private final HashMap<String, String> f7572a = new HashMap<>();

    /* renamed from: a */
    public void m8333a() {
        this.f7570a.m8305c();
    }

    /* renamed from: a */
    public void m8334a(String str, RequestIpType requestIpType, Map<String, String> map, String str2, InterfaceC3832i<C3848l> interfaceC3832i) {
        C3828e c3828eM8323a = C3846j.m8323a(this.f7568a, str, requestIpType, map, str2, this.f7572a, this.f7569a);
        c3828eM8323a.m8282b(str);
        c3828eM8323a.m8276a(requestIpType);
        if (HttpDnsLog.m8384a()) {
            HttpDnsLog.m8381a("start resolve ip request for " + str + " " + requestIpType);
        }
        this.f7570a.m8302a().mo8309a(this.f7568a, c3828eM8323a, interfaceC3832i);
    }

    public C3847k(C3800b c3800b, C3859d c3859d, C3806h c3806h) {
        this.f7568a = c3800b;
        this.f7571a = c3859d;
        this.f7570a = new C3840d(c3800b, c3859d);
        this.f7569a = c3806h;
    }

    /* renamed from: a */
    public void m8335a(ArrayList<String> arrayList, RequestIpType requestIpType, InterfaceC3832i<C3837a> interfaceC3832i) {
        C3828e c3828eM8324a = C3846j.m8324a(this.f7568a, arrayList, requestIpType, this.f7569a);
        c3828eM8324a.m8276a(requestIpType);
        if (HttpDnsLog.m8384a()) {
            HttpDnsLog.m8381a("start resolve hosts async for " + arrayList.toString() + " " + requestIpType);
        }
        try {
            this.f7568a.m8150b().execute(new C3829f(new C3834k(new C3830g(new C3830g(new C3827d(c3828eM8324a, new C3838b()), new C3825b(this.f7568a.m8136a())), new C3852p(this.f7568a, this.f7571a, this.f7570a)), 1), interfaceC3832i));
        } catch (Throwable th) {
            interfaceC3832i.mo8220a(th);
        }
    }

    /* renamed from: a */
    public void m8336a(Map<String, String> map) {
        this.f7572a.clear();
        if (map != null) {
            this.f7572a.putAll(map);
        }
    }
}
