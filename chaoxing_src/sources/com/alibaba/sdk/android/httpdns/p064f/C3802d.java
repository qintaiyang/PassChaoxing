package com.alibaba.sdk.android.httpdns.p064f;

import android.content.Context;
import com.alibaba.sdk.android.httpdns.HttpDnsService;
import com.alibaba.sdk.android.httpdns.impl.ErrorImpl;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.f.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3802d {

    /* renamed from: a */
    private final InterfaceC3801c f7413a;

    /* renamed from: a */
    private final ErrorImpl f7414a = new ErrorImpl();

    /* renamed from: a */
    private final HashMap<String, HttpDnsService> f7415a = new HashMap<>();

    /* renamed from: a */
    public HttpDnsService m8162a(Context context, String str, String str2) {
        if (context == null) {
            HttpDnsLog.m8385b("init httpdns with null context!!");
            return this.f7414a;
        }
        if (str == null || str.equals("")) {
            HttpDnsLog.m8385b("init httpdns with emtpy account!!");
            return this.f7414a;
        }
        HttpDnsService httpDnsService = this.f7415a.get(str);
        if (httpDnsService == null) {
            HttpDnsService httpDnsServiceMo8161a = this.f7413a.mo8161a(context, str, str2);
            this.f7415a.put(str, httpDnsServiceMo8161a);
            return httpDnsServiceMo8161a;
        }
        if (httpDnsService instanceof C3803e) {
            ((C3803e) httpDnsService).m8173b(str2);
        }
        return httpDnsService;
    }

    public C3802d(InterfaceC3801c interfaceC3801c) {
        this.f7413a = interfaceC3801c;
    }
}
