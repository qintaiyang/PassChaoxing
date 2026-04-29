package com.umeng.message.proguard;

import java.net.HttpURLConnection;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.y0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31297y0 implements HostnameVerifier {

    /* renamed from: a */
    public final /* synthetic */ HttpURLConnection f120375a;

    public C31297y0(HttpURLConnection httpURLConnection) {
        this.f120375a = httpURLConnection;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        String requestProperty = this.f120375a.getRequestProperty("Host");
        if (requestProperty == null) {
            requestProperty = this.f120375a.getURL().getHost();
        }
        return HttpsURLConnection.getDefaultHostnameVerifier().verify(requestProperty, sSLSession);
    }
}
