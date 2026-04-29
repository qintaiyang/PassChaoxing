package com.ksyun.media.player.https;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class KsyHttpClient implements HttpResponseListener {

    /* renamed from: a */
    private C28271a f106707a;

    /* renamed from: b */
    private long f106708b;

    private native void _NativeResponse(long j11, int i11, String str);

    public void cancelHttpRequest() {
        C28271a c28271a = this.f106707a;
        if (c28271a != null) {
            c28271a.m113668a();
        }
    }

    @Override // com.ksyun.media.player.https.HttpResponseListener
    public void onHttpResponse(KsyHttpResponse ksyHttpResponse) {
        _NativeResponse(this.f106708b, ksyHttpResponse.getResponseCode(), ksyHttpResponse.getData());
    }

    public void performHttpRequest(String str) {
        C28271a c28271a = this.f106707a;
        if (c28271a != null) {
            c28271a.m113671a(str);
        }
    }

    public void performHttpsRequest(String str) {
        C28271a c28271a = this.f106707a;
        if (c28271a != null) {
            c28271a.m113674b(str);
        }
    }

    public void setConnectTimetout(int i11) {
        this.f106707a.m113673b(i11);
    }

    public void setHandler(long j11) {
        this.f106708b = j11;
    }

    public void setRequestProperty(String str, String str2) {
        C28271a c28271a = this.f106707a;
        if (c28271a != null) {
            c28271a.m113672a(str, str2);
        }
    }

    public void setTimeout(int i11) {
        this.f106707a.m113669a(i11);
    }

    public KsyHttpClient() {
        this.f106707a = null;
        C28271a c28271a = new C28271a();
        this.f106707a = c28271a;
        c28271a.m113670a(this);
    }
}
