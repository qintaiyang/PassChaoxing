package com.tencent.open.p450a;

import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.open.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C30382c implements InterfaceC30386g {

    /* renamed from: a */
    private String f115646a;

    /* renamed from: b */
    private int f115647b;

    /* renamed from: c */
    private int f115648c;

    /* renamed from: d */
    private int f115649d;

    /* renamed from: e */
    private String f115650e;

    /* renamed from: f */
    private Map<String, List<String>> f115651f = new HashMap();

    @Override // com.tencent.open.p450a.InterfaceC30386g
    /* renamed from: a */
    public String mo123030a() {
        return this.f115646a;
    }

    @Override // com.tencent.open.p450a.InterfaceC30386g
    /* renamed from: b */
    public int mo123031b() {
        return this.f115647b;
    }

    @Override // com.tencent.open.p450a.InterfaceC30386g
    /* renamed from: c */
    public int mo123032c() {
        return this.f115648c;
    }

    @Override // com.tencent.open.p450a.InterfaceC30386g
    /* renamed from: d */
    public int mo123033d() {
        return this.f115649d;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + hashCode() + "\ncontent = [" + this.f115646a + "]\nresponseSize = " + this.f115647b + "\nrequestSize = " + this.f115648c + "\nresultCode = " + this.f115649d + "\nerrorMsg = " + this.f115650e;
    }

    public C30382c(HttpURLConnection httpURLConnection, String str, int i11, int i12, int i13, String str2) {
        Map<String, List<String>> headerFields;
        this.f115646a = str;
        this.f115647b = i11;
        this.f115648c = i12;
        this.f115649d = i13;
        this.f115650e = str2;
        if (httpURLConnection != null && (headerFields = httpURLConnection.getHeaderFields()) != null) {
            this.f115651f.putAll(headerFields);
        }
    }
}
