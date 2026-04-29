package com.tencent.open.p450a;

import java.io.IOException;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.open.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C30383d implements InterfaceC30386g {

    /* renamed from: a */
    private Response f115652a;

    /* renamed from: b */
    private String f115653b = null;

    /* renamed from: c */
    private int f115654c;

    /* renamed from: d */
    private int f115655d;

    /* renamed from: e */
    private int f115656e;

    @Override // com.tencent.open.p450a.InterfaceC30386g
    /* renamed from: a */
    public String mo123030a() throws IOException {
        if (this.f115653b == null) {
            ResponseBody responseBodyBody = this.f115652a.body();
            if (responseBodyBody != null) {
                this.f115653b = responseBodyBody.string();
            }
            if (this.f115653b == null) {
                this.f115653b = "";
            }
        }
        return this.f115653b;
    }

    @Override // com.tencent.open.p450a.InterfaceC30386g
    /* renamed from: b */
    public int mo123031b() {
        return this.f115656e;
    }

    @Override // com.tencent.open.p450a.InterfaceC30386g
    /* renamed from: c */
    public int mo123032c() {
        return this.f115655d;
    }

    @Override // com.tencent.open.p450a.InterfaceC30386g
    /* renamed from: d */
    public int mo123033d() {
        return this.f115654c;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + hashCode() + this.f115653b + this.f115654c + this.f115655d + this.f115656e;
    }

    public C30383d(Response response, int i11) {
        this.f115652a = response;
        this.f115655d = i11;
        this.f115654c = response.code();
        ResponseBody responseBodyBody = this.f115652a.body();
        if (responseBodyBody != null) {
            this.f115656e = (int) responseBodyBody.contentLength();
        } else {
            this.f115656e = 0;
        }
    }
}
