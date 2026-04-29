package com.alibaba.sdk.android.httpdns.p097f;

import android.content.Context;
import com.alibaba.sdk.android.httpdns.HttpDnsService;
import com.alibaba.sdk.android.httpdns.impl.ErrorImpl;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.f.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4328d {

    /* renamed from: a */
    private final InterfaceC4327c f9140a;

    /* renamed from: a */
    private final ErrorImpl f9141a = new ErrorImpl();

    /* renamed from: a */
    private final HashMap<String, HttpDnsService> f9142a = new HashMap<>();

    /* renamed from: a */
    public HttpDnsService m11444a(Context context, String str, String str2) {
        if (context == null) {
            HttpDnsLog.m11667b("init httpdns with null context!!");
            return this.f9141a;
        }
        if (str == null || str.equals("")) {
            HttpDnsLog.m11667b("init httpdns with emtpy account!!");
            return this.f9141a;
        }
        HttpDnsService httpDnsService = this.f9142a.get(str);
        if (httpDnsService == null) {
            HttpDnsService httpDnsServiceMo11443a = this.f9140a.mo11443a(context, str, str2);
            this.f9142a.put(str, httpDnsServiceMo11443a);
            return httpDnsServiceMo11443a;
        }
        if (httpDnsService instanceof C4329e) {
            ((C4329e) httpDnsService).m11455b(str2);
        }
        return httpDnsService;
    }

    public C4328d(InterfaceC4327c interfaceC4327c) {
        this.f9140a = interfaceC4327c;
    }
}
